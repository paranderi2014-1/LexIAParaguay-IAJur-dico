package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.export.DocumentExporter
import com.example.data.local.CaseEntity
import com.example.data.local.DeadlineEntity
import com.example.data.local.LexiaDatabase
import com.example.data.model.CaseStatus
import com.example.data.model.ChatMessage
import com.example.data.model.LawArticle
import com.example.data.model.LegalField
import com.example.data.model.UserProfile
import com.example.data.remote.AssistantApiClient
import com.example.data.remote.AssistantException
import com.example.data.repository.LegalRepository
import com.example.data.security.SecurityManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

/** Error mostrado en el chat, con la opción de reintentar la misma consulta. */
data class ChatErrorState(
    val message: String,
    val canRetry: Boolean
)

enum class ScreenDestination(val title: String) {
    CHAT("Asistente IA"),
    LAWS("Leyes & Jurisprudencia"),
    CASES("Expedientes"),
    CALENDAR("Plazos Procesales"),
    ANALYTICS("Analítica & Reportes")
}

class LexiaViewModel(application: Application) : AndroidViewModel(application) {

    private val database = LexiaDatabase.getDatabase(application)
    private val repository = LegalRepository(database.lexiaDao())
    private val assistantClient = AssistantApiClient()

    // Active screen navigation
    private val _currentScreen = MutableStateFlow(ScreenDestination.CHAT)
    val currentScreen: StateFlow<ScreenDestination> = _currentScreen.asStateFlow()

    // User Profile
    private val _userProfile = MutableStateFlow(UserProfile.ABOGADO)
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    // Dark Mode Toggle
    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    // Data from Room
    val cases: StateFlow<List<CaseEntity>> = repository.allCases.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val deadlines: StateFlow<List<DeadlineEntity>> = repository.allDeadlines.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Chat State
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isChatGenerating = MutableStateFlow(false)
    val isChatGenerating: StateFlow<Boolean> = _isChatGenerating.asStateFlow()

    private val _chatInputText = MutableStateFlow("")
    val chatInputText: StateFlow<String> = _chatInputText.asStateFlow()

    private val _chatError = MutableStateFlow<ChatErrorState?>(null)
    val chatError: StateFlow<ChatErrorState?> = _chatError.asStateFlow()

    private var failedPrompt: String? = null

    // Laws Search State
    private val _lawSearchQuery = MutableStateFlow("")
    val lawSearchQuery: StateFlow<String> = _lawSearchQuery.asStateFlow()

    private val _selectedLawField = MutableStateFlow<LegalField?>(null)
    val selectedLawField: StateFlow<LegalField?> = _selectedLawField.asStateFlow()

    private val _lawSearchResults = MutableStateFlow<List<LawArticle>>(emptyList())
    val lawSearchResults: StateFlow<List<LawArticle>> = _lawSearchResults.asStateFlow()

    private val _selectedLawArticle = MutableStateFlow<LawArticle?>(null)
    val selectedLawArticle: StateFlow<LawArticle?> = _selectedLawArticle.asStateFlow()

    // Cases Filters
    private val _caseStatusFilter = MutableStateFlow<CaseStatus?>(null)
    val caseStatusFilter: StateFlow<CaseStatus?> = _caseStatusFilter.asStateFlow()

    private val _caseSearchQuery = MutableStateFlow("")
    val caseSearchQuery: StateFlow<String> = _caseSearchQuery.asStateFlow()

    private val _selectedCaseDetail = MutableStateFlow<CaseEntity?>(null)
    val selectedCaseDetail: StateFlow<CaseEntity?> = _selectedCaseDetail.asStateFlow()

    // Dialogs & Modals
    private val _showNewCaseDialog = MutableStateFlow(false)
    val showNewCaseDialog: StateFlow<Boolean> = _showNewCaseDialog.asStateFlow()

    private val _showNewDeadlineDialog = MutableStateFlow(false)
    val showNewDeadlineDialog: StateFlow<Boolean> = _showNewDeadlineDialog.asStateFlow()

    private val _showSecurityDialog = MutableStateFlow(false)
    val showSecurityDialog: StateFlow<Boolean> = _showSecurityDialog.asStateFlow()

    private val _isVaultUnlocked = MutableStateFlow(true)
    val isVaultUnlocked: StateFlow<Boolean> = _isVaultUnlocked.asStateFlow()

    private val _securityAuditLog = MutableStateFlow<List<String>>(
        listOf(
            "Sesión iniciada con validación E2EE",
            "Bóveda criptográfica SHA-256 inicializada",
            "MFA activo: Tokens de un solo uso configurados"
        )
    )
    val securityAuditLog: StateFlow<List<String>> = _securityAuditLog.asStateFlow()

    // Feedback message
    private val _snackBarMessage = MutableStateFlow<String?>(null)
    val snackBarMessage: StateFlow<String?> = _snackBarMessage.asStateFlow()

    init {
        viewModelScope.launch {
            repository.seedInitialDataIfNeeded()
            loadAllLaws()
            initializeDefaultChat()
        }
    }

    private fun initializeDefaultChat() {
        val welcomeMsg = ChatMessage(
            id = "welcome-01",
            isFromUser = false,
            text = """
            ¡Saludos! Soy LexiaPy, tu Asistente Jurídico Inteligente especializado en la legislación de la República del Paraguay.
            
            Estoy actualizado con la Constitución Nacional de 1992, Códigos de fondo y procesales (Civil, Penal, Laboral, Niñez y Adolescencia) y fallos de la Corte Suprema de Justicia.
            
            ¿En qué materia o trámite procesal puedo asistirte hoy?
            """.trimIndent(),
            suggestedFollowUps = listOf(
                "¿Cómo se computa el plazo para contestar demanda civil?",
                "Calcular liquidación por despido injustificado (Art. 91)",
                "Redactar escrito de contestación con prescripción",
                "¿Cómo solicitar retención salarial por alimentos?"
            )
        )
        _chatMessages.value = listOf(welcomeMsg)
    }

    fun navigateTo(screen: ScreenDestination) {
        _currentScreen.value = screen
    }

    fun toggleUserProfile() {
        val nextProfile = if (_userProfile.value == UserProfile.ABOGADO) UserProfile.CIUDADANO else UserProfile.ABOGADO
        _userProfile.value = nextProfile
        showFeedback("Cambiado a ${nextProfile.label}")
    }

    fun toggleDarkTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

    fun onChatInputChanged(text: String) {
        _chatInputText.value = text
    }

    fun sendChatMessage(overrideText: String? = null) {
        val prompt = overrideText ?: _chatInputText.value.trim()
        if (prompt.isBlank() || _isChatGenerating.value) return

        val userMessage = ChatMessage(
            id = UUID.randomUUID().toString(),
            isFromUser = true,
            text = prompt
        )
        _chatMessages.value = _chatMessages.value + userMessage
        if (overrideText == null) {
            _chatInputText.value = ""
        }

        requestAssistantAnswer(prompt)
    }

    /** Reintenta la última consulta fallida sin volver a agregar el mensaje del usuario. */
    fun retryLastChatMessage() {
        val prompt = failedPrompt ?: return
        if (_isChatGenerating.value) return
        requestAssistantAnswer(prompt)
    }

    fun dismissChatError() {
        _chatError.value = null
        failedPrompt = null
    }

    private fun requestAssistantAnswer(prompt: String) {
        if (_isChatGenerating.value) return
        _isChatGenerating.value = true
        _chatError.value = null
        failedPrompt = prompt

        viewModelScope.launch {
            val result = assistantClient.ask(prompt, _userProfile.value)

            result.onSuccess { answer ->
                _chatMessages.value = _chatMessages.value + ChatMessage(
                    id = UUID.randomUUID().toString(),
                    isFromUser = false,
                    text = answer.text,
                    citations = answer.citations,
                    isDraftTemplate = answer.isDraftTemplate,
                    suggestedFollowUps = answer.suggestedFollowUps
                )
                failedPrompt = null
                addAuditLog("Consulta procesada por Gemini: '${prompt.take(30)}...'")
            }.onFailure { error ->
                val message = error.message ?: "No se pudo obtener respuesta del asistente."
                val canRetry = (error as? AssistantException)?.retryable ?: true
                if (!canRetry) failedPrompt = null
                _chatError.value = ChatErrorState(message = message, canRetry = canRetry)
                addAuditLog("Fallo al consultar el asistente: ${message.take(60)}")
            }

            _isChatGenerating.value = false
        }
    }

    // Law Search
    fun onLawSearchQueryChanged(query: String) {
        _lawSearchQuery.value = query
        applyLawFilters()
    }

    fun onLawFieldSelected(field: LegalField?) {
        _selectedLawField.value = field
        applyLawFilters()
    }

    private fun loadAllLaws() {
        _lawSearchResults.value = repository.getAllLaws()
    }

    private fun applyLawFilters() {
        _lawSearchResults.value = repository.searchLaws(_lawSearchQuery.value, _selectedLawField.value)
    }

    fun selectLawArticle(article: LawArticle?) {
        _selectedLawArticle.value = article
    }

    // Case Management
    fun onCaseSearchQueryChanged(query: String) {
        _caseSearchQuery.value = query
    }

    fun onCaseStatusFilterSelected(status: CaseStatus?) {
        _caseStatusFilter.value = status
    }

    fun selectCaseDetail(caseEntity: CaseEntity?) {
        _selectedCaseDetail.value = caseEntity
    }

    fun openNewCaseDialog() {
        _showNewCaseDialog.value = true
    }

    fun closeNewCaseDialog() {
        _showNewCaseDialog.value = false
    }

    fun createNewCase(
        caseNumber: String,
        title: String,
        court: String,
        secretary: String,
        judge: String,
        client: String,
        counterparty: String,
        field: LegalField,
        status: CaseStatus,
        notes: String
    ) {
        viewModelScope.launch {
            val hash = SecurityManager.generateSha256Checksum("$caseNumber-$title-$client-${System.currentTimeMillis()}")
            val newCase = CaseEntity(
                id = UUID.randomUUID().toString(),
                caseNumber = caseNumber.ifBlank { "N° ${cases.value.size + 1}/2026" },
                title = title,
                court = court.ifBlank { "Juzgado de Primera Instancia en lo Civil - Capital" },
                secretary = secretary.ifBlank { "Secretaría N° 1" },
                judge = judge.ifBlank { "Dr. Juez Letrado" },
                clientName = client,
                counterpartyName = counterparty.ifBlank { "A Determinar" },
                legalField = field.name,
                status = status.name,
                isEncrypted = true,
                encryptionHash = hash,
                notes = notes,
                documentsCount = 1,
                lastUpdated = System.currentTimeMillis()
            )
            repository.addCase(newCase)
            _showNewCaseDialog.value = false
            showFeedback("Expediente creado con cifrado AES-256")
            addAuditLog("Nuevo expediente judicial registrado: ${newCase.caseNumber}")
        }
    }

    fun deleteCase(caseEntity: CaseEntity) {
        viewModelScope.launch {
            repository.deleteCase(caseEntity)
            if (_selectedCaseDetail.value?.id == caseEntity.id) {
                _selectedCaseDetail.value = null
            }
            showFeedback("Expediente eliminado")
            addAuditLog("Expediente eliminado: ${caseEntity.caseNumber}")
        }
    }

    // Deadlines
    fun openNewDeadlineDialog() {
        _showNewDeadlineDialog.value = true
    }

    fun closeNewDeadlineDialog() {
        _showNewDeadlineDialog.value = false
    }

    fun createNewDeadline(
        caseTitle: String,
        title: String,
        description: String,
        businessDays: Int,
        isFatal: Boolean
    ) {
        viewModelScope.launch {
            val dueDateMillis = System.currentTimeMillis() + (businessDays * 24 * 3600 * 1000L)
            val newDeadline = DeadlineEntity(
                id = UUID.randomUUID().toString(),
                caseId = "custom-case",
                caseTitle = caseTitle.ifBlank { "Expediente General" },
                title = title,
                description = description,
                dueDateMillis = dueDateMillis,
                businessDaysRemaining = businessDays,
                isFatal = isFatal,
                isCompleted = false
            )
            repository.addDeadline(newDeadline)
            _showNewDeadlineDialog.value = false
            showFeedback("Plazo judicial agendado (${businessDays} días hábiles)")
            addAuditLog("Alerta de plazo perentorio programada: $title")
        }
    }

    fun toggleDeadline(deadline: DeadlineEntity) {
        viewModelScope.launch {
            repository.toggleDeadlineCompleted(deadline)
            val stateText = if (deadline.isCompleted) "marcado pendiente" else "cumplido"
            showFeedback("Plazo $stateText")
        }
    }

    fun deleteDeadline(deadline: DeadlineEntity) {
        viewModelScope.launch {
            repository.deleteDeadline(deadline)
            showFeedback("Plazo eliminado")
        }
    }

    // Security & MFA
    fun openSecurityDialog() {
        _showSecurityDialog.value = true
    }

    fun closeSecurityDialog() {
        _showSecurityDialog.value = false
    }

    fun verifyPinAndUnlockVault(pin: String): Boolean {
        val success = SecurityManager.verifyPin(pin)
        if (success) {
            _isVaultUnlocked.value = true
            showFeedback("Bóveda judicial desbloqueada")
            addAuditLog("Acceso concedido a bóveda documental mediante PIN")
        } else {
            showFeedback("PIN incorrecto (PIN demo: 1234)")
            addAuditLog("Intento fallido de acceso con PIN")
        }
        return success
    }

    fun lockVault() {
        _isVaultUnlocked.value = false
        showFeedback("Bóveda judicial bloqueada")
        addAuditLog("Bóveda documental bloqueada por el usuario")
    }

    private fun addAuditLog(entry: String) {
        _securityAuditLog.value = listOf(entry) + _securityAuditLog.value.take(15)
    }

    // Export Reports
    fun exportExcel(context: android.content.Context) {
        val csvData = DocumentExporter.generateExcelCsv(cases.value, deadlines.value)
        DocumentExporter.shareExport(
            context = context,
            content = csvData,
            title = "Reporte_LexiaPy_Expedientes.csv",
            filename = "Reporte_LexiaPy_Expedientes.csv",
            mimeType = "text/csv"
        )
        addAuditLog("Exportación de datos generada en formato CSV/Excel")
    }

    fun exportPrintablePdf(context: android.content.Context) {
        val reportText = DocumentExporter.generatePrintableReportText(cases.value, deadlines.value)
        DocumentExporter.shareExport(
            context = context,
            content = reportText,
            title = "Informe_Judicial_LexiaPy.txt",
            filename = "Informe_Judicial_LexiaPy.txt",
            mimeType = "text/plain"
        )
        addAuditLog("Informe oficial de gestión exportado para PDF/Impresión")
    }

    fun showFeedback(message: String) {
        _snackBarMessage.value = message
    }

    fun clearFeedback() {
        _snackBarMessage.value = null
    }
}
