package com.example

import android.graphics.Bitmap
import android.graphics.Canvas
import android.view.View
import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.example.data.local.CaseEntity
import com.example.data.local.DeadlineEntity
import com.example.data.model.ChatMessage
import com.example.data.model.LegalField
import com.example.data.model.LawArticle
import com.example.data.model.UserProfile
import com.example.ui.components.LexiaAppShell
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.CalendarScreen
import com.example.ui.screens.CasesScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.LawSearchScreen
import com.example.ui.theme.LexiaPyTheme
import com.example.ui.viewmodel.ScreenDestination
import kotlinx.coroutines.flow.emptyFlow
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File
import java.io.FileOutputStream

/**
 * One-off visual check: renders the redesigned shell and screens to PNG files so
 * the result can be reviewed. Not part of the product test suite.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w1280dp-h900dp-xhdpi")
class LexiaVisualCheckTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    private fun capture(name: String) {
        composeRule.waitForIdle()
        val activity = composeRule.activity
        val metrics = activity.resources.displayMetrics
        val width = metrics.widthPixels
        val height = metrics.heightPixels
        val decor: View = activity.window.decorView
        if (decor.width != width || decor.height != height) {
            decor.measure(
                View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(height, View.MeasureSpec.EXACTLY)
            )
            decor.layout(0, 0, width, height)
        }
        composeRule.waitForIdle()
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        decor.draw(Canvas(bitmap))
        val dir = File("/workspace/app/build/screens").apply { mkdirs() }
        FileOutputStream(File(dir, "$name.png")).use {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
        }
    }

    private fun shell(screen: ScreenDestination, content: @Composable () -> Unit) {
        composeRule.setContent {
            LexiaPyTheme(darkTheme = false) {
                LexiaAppShell(
                    currentScreen = screen,
                    userProfile = UserProfile.ABOGADO,
                    isDarkTheme = false,
                    isVaultUnlocked = true,
                    alertsCount = 3,
                    searchValue = "",
                    onSearchValueChange = {},
                    onSearchSubmit = {},
                    onNavigate = {},
                    onToggleProfile = {},
                    onToggleDarkTheme = {},
                    onOpenSecurity = {},
                    onOpenNotifications = {},
                    content = content
                )
            }
        }
    }

    private val sampleCases = listOf(
        CaseEntity(
            id = "c1",
            caseNumber = "N° 142/2026",
            title = "Demanda de indemnización por daño moral",
            court = "Juzgado Civil N° 4",
            secretary = "Secretaría 2",
            judge = "Abg. M. González",
            clientName = "María Fernández",
            counterpartyName = "Transporte del Sur S.A.",
            legalField = "CIVIL_COMERCIAL",
            status = "EN_TRAMITE",
            isEncrypted = true,
            encryptionHash = "9f2c41a8be7730d5c1a4",
            notes = "Audiencia preliminar fijada.",
            documentsCount = 4
        ),
        CaseEntity(
            id = "c2",
            caseNumber = "N° 87/2026",
            title = "Despido injustificado y diferencias salariales",
            court = "Juzgado Laboral N° 1",
            secretary = "Secretaría 1",
            judge = "Abg. R. Villalba",
            clientName = "Jorge Ramírez",
            counterpartyName = "Comercial Itapúa S.A.",
            legalField = "LABORAL",
            status = "PLAZO_URGENTE",
            isEncrypted = true,
            encryptionHash = "4be9d2aa1170f6c8b3de",
            notes = "",
            documentsCount = 2
        )
    )

    private val sampleDeadlines = listOf(
        DeadlineEntity(
            id = "d1",
            caseId = "c1",
            caseTitle = "N° 142/2026 - Demanda de indemnización",
            title = "Contestar demanda",
            description = "Presentar contestación con excepciones previas.",
            dueDateMillis = System.currentTimeMillis() + 2L * 86_400_000,
            businessDaysRemaining = 2,
            isFatal = true,
            isCompleted = false
        ),
        DeadlineEntity(
            id = "d2",
            caseId = "c2",
            caseTitle = "N° 87/2026 - Despido injustificado",
            title = "Audiencia preliminar",
            description = "",
            dueDateMillis = System.currentTimeMillis() + 9L * 86_400_000,
            businessDaysRemaining = 7,
            isFatal = false,
            isCompleted = false
        )
    )

    private val sampleLaws = listOf(
        LawArticle(
            id = "l1",
            codeName = "Código Procesal Civil",
            articleNumber = "Art. 396",
            title = "Plazo para contestar la demanda",
            field = LegalField.CIVIL_COMERCIAL,
            content = "El demandado deberá contestar la demanda dentro del plazo de nueve días hábiles, contados desde la notificación de la providencia que la tenga por presentada.",
            jurisprudenceQuote = "CSJ, Sala Civil, Ac. y Sent. N° 412/2019: el plazo es perentorio e improrrogable."
        ),
        LawArticle(
            id = "l2",
            codeName = "Código del Trabajo",
            articleNumber = "Art. 91",
            title = "Indemnización por despido injustificado",
            field = LegalField.LABORAL,
            content = "El trabajador despedido sin justa causa tendrá derecho a una indemnización equivalente a quince jornales por cada año de servicio o fracción mayor de seis meses.",
            jurisprudenceQuote = null
        )
    )

    private val sampleMessages = listOf(
        ChatMessage(
            id = "m1",
            isFromUser = true,
            text = "¿Cuál es el plazo para contestar una demanda ordinaria?"
        ),
        ChatMessage(
            id = "m2",
            isFromUser = false,
            text = "El Art. 396 del Código Procesal Civil establece un plazo de nueve días hábiles para contestar la demanda, contados desde la notificación de la providencia que la tenga por presentada.",
            analysisMode = "Búsqueda web"
        )
    )

    @Test
    fun chatDesktop() {
        shell(ScreenDestination.CHAT) {
            ChatScreen(
                messages = sampleMessages,
                isGenerating = false,
                inputText = "",
                userProfile = UserProfile.ABOGADO,
                cases = sampleCases,
                linkedCaseId = "c1",
                savedConversations = emptyList(),
                observeMessages = { emptyFlow() },
                onSelectLinkedCase = {},
                onSaveConsultation = { _, _ -> },
                onInputChanged = {},
                onSendMessage = {}
            )
        }
        capture("chat_desktop")
    }

    @Test
    @Config(sdk = [34], qualifiers = "w420dp-h900dp-xhdpi")
    fun chatMobile() {
        shell(ScreenDestination.CHAT) {
            ChatScreen(
                messages = sampleMessages,
                isGenerating = false,
                inputText = "",
                userProfile = UserProfile.ABOGADO,
                cases = sampleCases,
                linkedCaseId = "c1",
                savedConversations = emptyList(),
                observeMessages = { emptyFlow() },
                onSelectLinkedCase = {},
                onSaveConsultation = { _, _ -> },
                onInputChanged = {},
                onSendMessage = {}
            )
        }
        capture("chat_mobile")
    }

    @Test
    fun casesDesktop() {
        shell(ScreenDestination.CASES) {
            CasesScreen(
                cases = sampleCases,
                clients = emptyList(),
                caseDocuments = emptyList(),
                caseConversations = emptyList(),
                templates = emptyList(),
                contractAnalyses = emptyList(),
                selectedFindings = emptyList(),
                isAnalyzingContract = false,
                isGeneratingDocument = false,
                searchQuery = "",
                statusFilter = null,
                selectedCase = null,
                showNewCaseDialog = false,
                onSearchChanged = {},
                onStatusFilterSelected = {},
                onSelectCase = {},
                onOpenNewCaseDialog = {},
                onCloseNewCaseDialog = {},
                onCreateCase = { _, _, _, _, _, _, _, _, _, _, _ -> },
                onCloseCase = {},
                onDeleteCase = {},
                onSaveClient = { _, _, _, _, _, _, _, _, _, _ -> },
                onDeleteClient = {},
                onAttachDocument = { _, _ -> },
                onGenerateDocument = { _, _, _, _, _ -> },
                onSaveDocumentVersion = { _, _ -> },
                onRestoreDocumentVersion = { _, _ -> },
                onApproveDocument = {},
                onDeleteDocument = {},
                onExportDocPdf = {},
                onExportDocx = {},
                onSelectAnalysis = {},
                onAnalyzeContractText = { _, _, _ -> },
                onMarkContractReviewed = {}
            )
        }
        capture("cases_desktop")
    }

    @Test
    fun lawsDesktop() {
        shell(ScreenDestination.LAWS) {
            LawSearchScreen(
                laws = sampleLaws,
                searchQuery = "",
                selectedField = null,
                selectedArticle = null,
                onSearchQueryChanged = {},
                onFieldSelected = {},
                onSelectArticle = {},
                onAskAiAboutArticle = {}
            )
        }
        capture("laws_desktop")
    }

    @Test
    fun calendarDesktop() {
        shell(ScreenDestination.CALENDAR) {
            CalendarScreen(
                deadlines = sampleDeadlines,
                cases = sampleCases,
                alerts = emptyList(),
                showNewDeadlineDialog = false,
                onOpenNewDeadlineDialog = {},
                onCloseNewDeadlineDialog = {},
                onCreateDeadline = { _, _, _, _, _, _, _, _, _ -> },
                onDispatchPendingAlerts = {},
                onToggleDeadline = {},
                onDeleteDeadline = {}
            )
        }
        capture("calendar_desktop")
    }

    @Test
    fun analyticsDesktop() {
        shell(ScreenDestination.ANALYTICS) {
            AnalyticsScreen(
                cases = sampleCases,
                clients = emptyList(),
                documents = emptyList(),
                deadlines = sampleDeadlines,
                alerts = emptyList(),
                contractAnalyses = emptyList(),
                auditLogs = listOf("Acceso a bóveda verificado", "Documento exportado en PDF"),
                onExportExcel = {},
                onExportPdf = {}
            )
        }
        capture("analytics_desktop")
    }

    @Test
    @Config(qualifiers = "w420dp-h880dp-xhdpi")
    fun casesMobile() {
        shell(ScreenDestination.CASES) {
            CasesScreen(
                cases = sampleCases,
                clients = emptyList(),
                caseDocuments = emptyList(),
                caseConversations = emptyList(),
                templates = emptyList(),
                contractAnalyses = emptyList(),
                selectedFindings = emptyList(),
                isAnalyzingContract = false,
                isGeneratingDocument = false,
                searchQuery = "",
                statusFilter = null,
                selectedCase = null,
                showNewCaseDialog = false,
                onSearchChanged = {},
                onStatusFilterSelected = {},
                onSelectCase = {},
                onOpenNewCaseDialog = {},
                onCloseNewCaseDialog = {},
                onCreateCase = { _, _, _, _, _, _, _, _, _, _, _ -> },
                onCloseCase = {},
                onDeleteCase = {},
                onSaveClient = { _, _, _, _, _, _, _, _, _, _ -> },
                onDeleteClient = {},
                onAttachDocument = { _, _ -> },
                onGenerateDocument = { _, _, _, _, _ -> },
                onSaveDocumentVersion = { _, _ -> },
                onRestoreDocumentVersion = { _, _ -> },
                onApproveDocument = {},
                onDeleteDocument = {},
                onExportDocPdf = {},
                onExportDocx = {},
                onSelectAnalysis = {},
                onAnalyzeContractText = { _, _, _ -> },
                onMarkContractReviewed = {}
            )
        }
        capture("cases_mobile")
    }
}
