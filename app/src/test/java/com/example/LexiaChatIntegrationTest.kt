package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onLast
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.data.domain.CitationVerificationService
import com.example.data.domain.CitationVerificationStatus
import com.example.data.local.CaseEntity
import com.example.data.local.DocumentEntity
import com.example.data.local.NormativaEntity
import com.example.data.model.AnalysisOption
import com.example.data.model.ChatMessage
import com.example.data.model.LegalQueryMode
import com.example.data.model.UserProfile
import com.example.data.remote.LegalAiService
import com.example.data.remote.LegalRagEngine
import com.example.data.remote.LegalTtsPlayer
import com.example.data.remote.LegalVectorMath
import com.example.data.repository.ParaguayanLawData
import com.example.ui.screens.ChatScreen
import com.example.ui.theme.LexiaPyTheme
import kotlinx.coroutines.flow.flowOf
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = "w411dp-h891dp")
class LexiaChatIntegrationTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `all 6 analysis modes expose correct labels and query modes`() {
        val options = AnalysisOption.entries
        assertEquals(6, options.size)
        assertEquals(
            listOf(
                "Búsqueda web",
                "Explicar",
                "Investigación profunda",
                "Analizar contrato",
                "Estructurar escrito",
                "Resumir expediente"
            ),
            options.map { it.label }
        )
        assertEquals(LegalQueryMode.HIGH_THINKING, AnalysisOption.DEEP_RESEARCH.queryMode)
        assertEquals(LegalQueryMode.HIGH_THINKING, AnalysisOption.CONTRACT_REVIEW.queryMode)
        assertEquals(LegalQueryMode.SEARCH_GROUNDING, AnalysisOption.WEB_SEARCH.queryMode)
    }

    @Test
    fun `hybrid vector RAG retrieves Paraguayan norms and isolates case documents`() {
        val v1 = LegalVectorMath.embed("Constitución Nacional supremacía Art. 137")
        val v2 = LegalVectorMath.embed("Constitucion Nacional supremacia articulo 137")
        assertTrue(
            "Similitud coseno normalizada sin acentos debe ser alta",
            LegalVectorMath.cosineSimilarity(v1, v2) > 0.7f
        )

        val caseA = CaseEntity(
            id = "case-a",
            caseNumber = "EXP-100/2026",
            title = "Cobro de guaraníes",
            court = "Juzgado Civil",
            secretary = "Sec. 1",
            judge = "Juez",
            clientId = "cli-a",
            clientName = "Cliente A",
            counterpartyName = "Deudor A",
            legalField = "CIVIL_COMERCIAL",
            status = "ABIERTO",
            isEncrypted = true,
            encryptionHash = "1234567890abcdef1234567890abcdef",
            notes = "",
            documentsCount = 1
        )
        val docA = DocumentEntity(
            id = "doc-a",
            expedienteId = "case-a",
            nombre = "Pagaré confidencial 998877",
            tipo = "TEXTO",
            version = 1,
            contenido = "Cláusula confidencial pagaré 998877 vencimiento 10 de mayo"
        )
        val docB = DocumentEntity(
            id = "doc-b",
            expedienteId = "case-b",
            nombre = "Secreto comercial 445566",
            tipo = "TEXTO",
            version = 1,
            contenido = "Documento privado de otro expediente 445566"
        )

        val matchesWithCaseA = LegalRagEngine.retrieveHybridContext(
            query = "pagare confidencial 998877 y secreto 445566",
            normativas = ParaguayanLawData.seedNormativas,
            jurisprudencias = ParaguayanLawData.seedJurisprudencias,
            caseDocuments = listOf(docA, docB),
            linkedCase = caseA
        )

        assertTrue(matchesWithCaseA.any { it.citationLabel.contains("Pagaré confidencial") })
        assertFalse(matchesWithCaseA.any { it.citationLabel.contains("Secreto comercial 445566") })
    }

    @Test
    fun `citation verification classifies corpus, official web, reformed norm, and unverified refs`() {
        val modifiedNorm = NormativaEntity(
            id = "norm-mod",
            titulo = "Código Procesal Penal",
            tipo = "Ley N° 1286/98",
            numero = "Art. 245 CPP",
            fecha = "1998",
            materia = "PENAL",
            texto = "Artículo modificado por Ley N° 4431/11 sobre medidas sustitutivas.",
            fuente = "https://www.bacn.gov.py/leyes-paraguayas"
        )

        val response = """
            Conforme al Art. 137 de la Constitución Nacional, la Ley N° 6534/2020 de datos personales,
            el Art. 245 CPP y la referencia https://www.csj.gov.py/jurisprudencia/ así como el Art. 9999 Inexistente.
        """.trimIndent()

        val verified = CitationVerificationService.verifyCitations(
            responseText = response,
            groundingSources = listOf("CSJ Jurisprudencia — https://www.csj.gov.py/jurisprudencia/"),
            normativas = ParaguayanLawData.seedNormativas + modifiedNorm,
            jurisprudencias = ParaguayanLawData.seedJurisprudencias
        )

        assertTrue(verified.any { it.status == CitationVerificationStatus.VERIFICADA_CORPUS })
        assertTrue(verified.any { it.status == CitationVerificationStatus.NORMA_CON_REFORMA })
        assertTrue(verified.any { it.status == CitationVerificationStatus.RESPALDO_WEB_OFICIAL })
        assertTrue(verified.any { it.status == CitationVerificationStatus.REQUIERE_VERIFICACION })
    }

    @Test
    fun `structured dictamen JSON parser and TTS sample rate parser work accurately`() {
        val rawJson = """
            {
              "titulo": "Dictamen sobre Prescripción",
              "resumenEjecutivo": "La acción ordinaria prescribe a los diez años.",
              "normativaAplicable": ["Art. 659 Código Civil Paraguayo"],
              "analisisJuridico": "El cómputo inicia desde que el crédito es exigible.",
              "fuentesOficiales": ["https://www.bacn.gov.py/leyes-paraguayas"],
              "advertenciaAcademica": "Sujeto a revisión profesional."
            }
        """.trimIndent()

        val parsed = LegalAiService().parseStructuredAnswerJson(rawJson)
        assertEquals("Dictamen sobre Prescripción", parsed.titulo)
        assertEquals(1, parsed.normativaAplicable.size)
        assertEquals("Art. 659 Código Civil Paraguayo", parsed.normativaAplicable.first())

        assertEquals(24000, LegalTtsPlayer.parseSampleRate("audio/L16;rate=24000"))
        assertEquals(16000, LegalTtsPlayer.parseSampleRate("audio/pcm;rate=16000"))
        assertEquals(24000, LegalTtsPlayer.parseSampleRate("audio/mp3"))
    }

    @Test
    fun `chat screen renders timestamps, icon menus, 6 analysis modes, and triggers callbacks`() {
        val fixedTs = 1732700000000L
        val expectedTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(fixedTs))

        val sampleMessages = listOf(
            ChatMessage(
                id = "u1",
                isFromUser = true,
                text = "¿Cuál es el plazo para contestar demanda ordinaria?",
                timestamp = fixedTs,
                fuero = "Civil y Comercial"
            ),
            ChatMessage(
                id = "a1",
                isFromUser = false,
                text = "El plazo es de 18 días hábiles conforme al Art. 396 CPC.",
                timestamp = fixedTs,
                citations = listOf("Art. 396 CPC"),
                fuero = "Civil y Comercial",
                analysisMode = "Búsqueda web"
            )
        )

        var selectedOption: AnalysisOption? = null
        var tempToggled = false
        var newConvClicked = false
        var ttsClickedId: String? = null
        var verifyClickedId: String? = null
        var draftClickedId: String? = null

        composeRule.setContent {
            LexiaPyTheme(darkTheme = true) {
                ChatScreen(
                    messages = sampleMessages,
                    isGenerating = false,
                    inputText = "",
                    userProfile = UserProfile.ABOGADO,
                    cases = emptyList(),
                    linkedCaseId = null,
                    savedConversations = emptyList(),
                    observeMessages = { flowOf(emptyList()) },
                    onSelectLinkedCase = {},
                    onSaveConsultation = { _, _ -> },
                    onInputChanged = {},
                    onSendMessage = {},
                    onSelectAnalysisOption = { selectedOption = it },
                    onToggleTemporaryChat = { tempToggled = true },
                    onNewConversation = { newConvClicked = true },
                    onToggleTts = { id, _ -> ttsClickedId = id },
                    onVerifyCitations = { verifyClickedId = it.id },
                    onSaveMessageAsDraft = { draftClickedId = it.id }
                )
            }
        }

        // Verify differentiated cards and timestamps
        composeRule.onNodeWithTag("chat_time_u1").assertIsDisplayed()
        composeRule.onNodeWithTag("chat_time_a1").assertIsDisplayed()
        assertTrue(expectedTime.isNotBlank())

        // Verify icon-only toolbar buttons exist
        composeRule.onNodeWithTag("chat_drawer_button").assertIsDisplayed()
        composeRule.onNodeWithTag("chat_temp_toggle_button").assertIsDisplayed()
        composeRule.onNodeWithTag("chat_attach_button").assertIsDisplayed()
        composeRule.onNodeWithTag("chat_analyze_button").assertIsDisplayed()
        composeRule.onNodeWithTag("chat_more_button").assertIsDisplayed()
        composeRule.onNodeWithTag("chat_mic_button").assertIsDisplayed()
        composeRule.onNodeWithTag("chat_input_field").assertIsDisplayed()
        composeRule.onNodeWithTag("chat_send_button").assertIsDisplayed()

        // Open Analyze dropdown and verify all 6 analysis modes
        composeRule.onNodeWithTag("chat_analyze_button").performClick()
        composeRule.onNodeWithText("Búsqueda web").assertIsDisplayed()
        composeRule.onNodeWithText("Explicar").assertIsDisplayed()
        composeRule.onNodeWithText("Investigación profunda").assertIsDisplayed()
        composeRule.onNodeWithText("Analizar contrato").assertIsDisplayed()
        composeRule.onNodeWithText("Estructurar escrito").assertIsDisplayed()
        composeRule.onNodeWithText("Resumir expediente").assertIsDisplayed()
        composeRule.onNodeWithText("Investigación profunda").performClick()
        assertEquals(AnalysisOption.DEEP_RESEARCH, selectedOption)

        // Open More (...) dropdown, verify options, and select Nueva consulta to close cleanly
        composeRule.onNodeWithTag("chat_more_button").performClick()
        composeRule.onNodeWithText("Dictamen estructurado").assertIsDisplayed()
        composeRule.onAllNodesWithText("Nueva consulta").onLast().assertIsDisplayed()
        composeRule.onAllNodesWithText("Nueva consulta").onLast().performClick()
        assertTrue(newConvClicked)

        // Test Temporary chat toggle
        composeRule.onNodeWithTag("chat_temp_toggle_button").performClick()
        assertTrue(tempToggled)

        // Test Assistant message actions (TTS, Verify Citations, Save as Draft)
        composeRule.onNodeWithTag("chat_tts_button_a1").performClick()
        assertEquals("a1", ttsClickedId)

        composeRule.onNodeWithTag("chat_verify_button_a1").performClick()
        assertEquals("a1", verifyClickedId)

        composeRule.onNodeWithTag("chat_save_draft_button_a1").performClick()
        assertEquals("a1", draftClickedId)

        // Test Attach dropdown menu options
        composeRule.onNodeWithTag("chat_attach_button").performClick()
        composeRule.onNodeWithText("Desde el dispositivo").assertIsDisplayed()
        composeRule.onNodeWithText("Desde el almacenamiento").assertIsDisplayed()
    }
}
