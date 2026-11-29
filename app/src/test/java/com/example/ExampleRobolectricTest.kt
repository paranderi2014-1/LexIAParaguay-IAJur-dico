package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.export.DocumentExporter
import com.example.data.export.DocumentFileHelper
import com.example.data.local.CaseEntity
import com.example.data.local.ClientEntity
import com.example.data.local.DeadlineEntity
import com.example.data.local.DocumentEntity
import com.example.data.local.LexiaDatabase
import com.example.data.model.CaseStatus
import com.example.data.model.ChatMessage
import com.example.data.model.DocumentReviewStatus
import com.example.data.model.LegalField
import com.example.data.remote.LegalRagEngine
import com.example.data.repository.LegalRepository
import com.example.data.repository.ParaguayanLawData
import com.example.data.security.SecurityManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    private lateinit var context: Context
    private lateinit var db: LexiaDatabase
    private lateinit var repository: LegalRepository

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(context, LexiaDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = LegalRepository(dao = db.lexiaDao(), firestore = null)
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun `read string and firebase config from context`() {
        val appName = context.getString(R.string.app_name)
        val dbId = context.getString(R.string.firestore_database_id)
        assertEquals("LexiaPy", appName)
        assertTrue(dbId.contains("ai-studio-android-lexiapy"))
    }

    @Test
    fun `verify paraguayan laws and templates seed cleanly without fictional cases`() = runTest {
        repository.seedNormativeCatalogIfNeeded()

        val cases = repository.allCases.first()
        val deadlines = repository.allDeadlines.first()
        val norms = repository.allNormativas.first()
        val juris = repository.allJurisprudencias.first()
        val templates = repository.allTemplates.first()

        assertTrue("No debe sembrar casos ficticios", cases.isEmpty())
        assertTrue("No debe sembrar plazos ficticios", deadlines.isEmpty())
        assertTrue("Debe incluir normativas paraguayas", norms.size >= 15)
        assertTrue("Debe incluir referencias de jurisprudencia", juris.isNotEmpty())
        assertTrue("Debe incluir plantillas jurídicas", templates.size >= 6)
        assertTrue(norms.any { it.tipo.contains("Ley N° 6534/2020") })
    }

    @Test
    fun `verify legal RAG engine retrieves relevant Paraguayan articles`() {
        val matches = LegalRagEngine.retrieveContext(
            query = "plazo para contestar demanda ordinaria y prescripción",
            normativas = ParaguayanLawData.seedNormativas,
            jurisprudencias = ParaguayanLawData.seedJurisprudencias
        )
        assertTrue(matches.isNotEmpty())
        assertTrue(
            "Debe recuperar Art. 396 o Art. 145 CPC o Art. 659 CC",
            matches.any {
                it.citationLabel.contains("396") ||
                    it.citationLabel.contains("145") ||
                    it.citationLabel.contains("659")
            }
        )
    }

    @Test
    fun `verify template variable substitution and document versioning workflow`() = runTest {
        repository.seedNormativeCatalogIfNeeded()
        val template = repository.allTemplates.first().first { it.id == "tpl-nda-confidencialidad" }
        val rendered = repository.renderTemplate(
            template,
            mapOf(
                "CIUDAD" to "Asunción",
                "FECHA" to "26 de noviembre de 2026",
                "PARTE_DIVULGANTE" to "Parte A",
                "DOC_DIVULGANTE" to "80000001-0",
                "PARTE_RECEPTORA" to "Parte B",
                "DOC_RECEPTORA" to "80000002-1",
                "PROPOSITO" to "Evaluación técnica",
                "VIGENCIA_ANOS" to "3"
            )
        )
        assertFalse(rendered.contains("{{CIUDAD}}"))
        assertTrue(rendered.contains("Asunción"))
        assertTrue(rendered.contains("Ley N° 6534/2020"))

        val baseDoc = DocumentEntity(
            id = "doc-1",
            expedienteId = "case-1",
            nombre = "NDA Evaluación",
            tipo = "NDA",
            version = 1,
            contenido = rendered,
            estadoRevision = DocumentReviewStatus.BORRADOR_IA.name,
            sha256Hash = SecurityManager.generateSha256Checksum(rendered)
        )
        repository.saveDocument(baseDoc)
        val v2Result = repository.createDocumentVersion(baseDoc, "$rendered\nCláusula adicional.")
        assertTrue(v2Result.isSuccess)
        val v2 = v2Result.getOrNull()
        assertNotNull(v2)
        assertEquals(2, v2!!.version)

        val approved = repository.approveDocument(v2).getOrThrow()
        assertEquals(DocumentReviewStatus.REVISADO_APROBADO.name, approved.estadoRevision)
    }

    @Test
    fun `verify binary PDF and DOCX generation plus DOCX XML text extraction`() {
        val sampleText = "SEÑOR JUEZ DE PRIMERA INSTANCIA EN LO CIVIL Y COMERCIAL:\nObjeto: Promover demanda."
        val pdfBytes = DocumentExporter.generateBinaryPdfBytes("Escrito Judicial", sampleText)
        val pdfHeader = pdfBytes.take(5).toByteArray().toString(Charsets.US_ASCII)
        assertEquals("%PDF-", pdfHeader)

        val docxBytes = DocumentExporter.generateBinaryDocxBytes("Escrito Judicial", sampleText)
        assertTrue(docxBytes.isNotEmpty())
        val extracted = DocumentFileHelper.extractDocxText(docxBytes)
        assertTrue(extracted.contains("SEÑOR JUEZ"))
        assertTrue(extracted.contains("Promover demanda"))
    }

    @Test
    fun `verify client case consultation deadline and audit persistence`() = runTest {
        val client = ClientEntity(
            id = "cli-1",
            nombre = "Estudio",
            apellido = "Prueba",
            documento = "80012345-6",
            telefono = "",
            email = "",
            direccion = "Asunción",
            honorariosGs = 3500000L,
            estadoCrm = "ACTIVO"
        )
        repository.saveClient(client)

        val legalCase = CaseEntity(
            id = "exp-1",
            caseNumber = "N° 10/2026",
            title = "Expediente de verificación",
            court = "Juzgado Civil 1er Turno",
            secretary = "Sec. 1",
            judge = "Juez",
            clientId = client.id,
            clientName = "Estudio Prueba",
            counterpartyName = "Tercero",
            legalField = LegalField.CIVIL_COMERCIAL.name,
            status = CaseStatus.ABIERTO.name,
            isEncrypted = true,
            encryptionHash = SecurityManager.generateSha256Checksum("exp-1"),
            notes = "",
            documentsCount = 0
        )
        repository.addCase(legalCase)

        val convRes = repository.saveConsultationToCase(
            caseId = legalCase.id,
            userId = "uid-test",
            title = "Consulta Art. 396 CPC",
            chatMessages = listOf(
                ChatMessage("m1", true, "¿Cuál es el plazo?"),
                ChatMessage("m2", false, "18 días hábiles conforme Art. 396 CPC.", citations = listOf("Art. 396 CPC"))
            )
        )
        assertTrue(convRes.isSuccess)

        val deadline = DeadlineEntity(
            id = "ev-1",
            caseId = legalCase.id,
            caseTitle = legalCase.title,
            title = "Audiencia preliminar",
            description = "Comparecencia",
            eventType = "AUDIENCIA",
            dueDateMillis = System.currentTimeMillis() + 86400000L,
            businessDaysRemaining = 1,
            isFatal = true,
            isCompleted = false,
            reminderDaysBefore = 2
        )
        repository.addDeadline(deadline)

        assertEquals(1, repository.allClients.first().size)
        assertEquals(1, repository.allCases.first().size)
        assertEquals(1, repository.allConversations.first().size)
        assertEquals(1, repository.allDeadlines.first().size)
        assertTrue(repository.allAuditLogs.first().isNotEmpty())
    }

    @Test
    fun `verify excel CSV export structure and security manager`() {
        val csv = DocumentExporter.generateExcelCsv(emptyList(), emptyList())
        assertTrue("Debe comenzar con UTF-8 BOM", csv.startsWith("\uFEFF"))
        assertTrue("Debe contener encabezado de carátulas", csv.contains("EXPEDIENTES JUDICIALES"))

        val hash = SecurityManager.generateSha256Checksum("LexiaPy-Test-2026")
        assertEquals(64, hash.length)
        assertTrue(SecurityManager.verifyPin("1234"))
    }
}
