package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.domain.CitationVerificationDialogState
import com.example.data.domain.CitationVerificationService
import com.example.data.domain.VerifiedCitationItem
import com.example.data.export.DocumentExporter
import com.example.data.export.DocumentFileHelper
import com.example.data.local.AlertEntity
import com.example.data.local.AuditLogEntity
import com.example.data.local.CaseEntity
import com.example.data.local.ClientEntity
import com.example.data.local.ContractAnalysisEntity
import com.example.data.local.ContractFindingEntity
import com.example.data.local.ConversationEntity
import com.example.data.local.DeadlineEntity
import com.example.data.local.DocumentEntity
import com.example.data.local.JurisprudenciaEntity
import com.example.data.local.LexiaDatabase
import com.example.data.local.MessageEntity
import com.example.data.local.NormativaEntity
import com.example.data.local.TemplateEntity
import com.example.data.model.AnalysisOption
import com.example.data.model.CaseStatus
import com.example.data.model.ChatMessage
import com.example.data.model.DocumentReviewStatus
import com.example.data.model.JudicialEventType
import com.example.data.model.LawArticle
import com.example.data.model.LegalField
import com.example.data.model.PendingChatAttachment
import com.example.data.model.PlatformRole
import com.example.data.model.TtsPlaybackState
import com.example.data.model.UserProfile
import com.example.data.remote.FirestoreRepository
import com.example.data.remote.LegalStreamEvent
import com.example.data.remote.LegalTtsPlayer
import com.example.data.repository.LegalRepository
import com.example.data.repository.ParaguayanLawData
import com.example.data.security.NotificationHelper
import com.example.data.security.SecurityManager
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

private const val VM_TAG = "LexiaViewModel"

enum class ScreenDestination(val title: String) {
    CHAT("Asistente IA"),
    LAWS("Leyes & Jurisprudencia"),
    CASES("Expedientes"),
    CALENDAR("Plazos Procesales"),
    ANALYTICS("Analítica & Reportes")
}

class LexiaViewModel(
    application: Application,
    val currentUserId: String
) : AndroidViewModel(application) {

    private val database = LexiaDatabase.getDatabase(application)
    private val firestoreRepo = FirestoreRepository(application)
    private val repository = LegalRepository(
        dao = database.lexiaDao(),
        firestore = firestoreRepo
    )

    // Active screen navigation
    private val _currentScreen = MutableStateFlow(ScreenDestination.CHAT)
    val currentScreen: StateFlow<ScreenDestination> = _currentScreen.asStateFlow()

    // User Profile (Abogado / Ciudadano) & RBAC PlatformRole
    private val _userProfile = MutableStateFlow(UserProfile.ABOGADO)
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    private val _platformRole = MutableStateFlow(PlatformRole.ABOGADO)
    val platformRole: StateFlow<PlatformRole> = _platformRole.asStateFlow()

    // Dark Mode Toggle
    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    // Data from Room (13-table Master Schema)
    val clients: StateFlow<List<ClientEntity>> = repository.allClients.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val cases: StateFlow<List<CaseEntity>> = repository.allCases.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val deadlines: StateFlow<List<DeadlineEntity>> = repository.allDeadlines.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val allDocuments: StateFlow<List<DocumentEntity>> = repository.allDocuments.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val templates: StateFlow<List<TemplateEntity>> = repository.allTemplates.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val savedConversations: StateFlow<List<ConversationEntity>> = repository.allConversations.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val normativas: StateFlow<List<NormativaEntity>> = repository.allNormativas.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val jurisprudencias: StateFlow<List<JurisprudenciaEntity>> = repository.allJurisprudencias.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val alerts: StateFlow<List<AlertEntity>> = repository.allAlerts.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val contractAnalyses: StateFlow<List<ContractAnalysisEntity>> = repository.allContractAnalyses.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val persistedAuditLogs: StateFlow<List<AuditLogEntity>> = repository.allAuditLogs.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    val securityAuditLog: StateFlow<List<String>> = persistedAuditLogs
        .map { logs -> logs.map { "[${it.modulo}] ${it.detalle}" } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    // Chat State
    private val ttsPlayer = LegalTtsPlayer(application)

    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isChatGenerating = MutableStateFlow(false)
    val isChatGenerating: StateFlow<Boolean> = _isChatGenerating.asStateFlow()

    private val _chatInputText = MutableStateFlow("")
    val chatInputText: StateFlow<String> = _chatInputText.asStateFlow()

    private val _linkedChatCaseId = MutableStateFlow<String?>(null)
    val linkedChatCaseId: StateFlow<String?> = _linkedChatCaseId.asStateFlow()

    private val _selectedAnalysisOption = MutableStateFlow(AnalysisOption.WEB_SEARCH)
    val selectedAnalysisOption: StateFlow<AnalysisOption> = _selectedAnalysisOption.asStateFlow()

    private val _selectedFuero = MutableStateFlow("General")
    val selectedFuero: StateFlow<String> = _selectedFuero.asStateFlow()

    private val _isTemporaryChat = MutableStateFlow(false)
    val isTemporaryChat: StateFlow<Boolean> = _isTemporaryChat.asStateFlow()

    private val _isStructuredMode = MutableStateFlow(false)
    val isStructuredMode: StateFlow<Boolean> = _isStructuredMode.asStateFlow()

    private val _pendingAttachment = MutableStateFlow<PendingChatAttachment?>(null)
    val pendingAttachment: StateFlow<PendingChatAttachment?> = _pendingAttachment.asStateFlow()

    private val _ttsState = MutableStateFlow(TtsPlaybackState())
    val ttsState: StateFlow<TtsPlaybackState> = _ttsState.asStateFlow()

    private val _citationVerificationState = MutableStateFlow<CitationVerificationDialogState?>(null)
    val citationVerificationState: StateFlow<CitationVerificationDialogState?> = _citationVerificationState.asStateFlow()

    private var chatStreamJob: Job? = null

    // Laws Search State
    private val _lawSearchQuery = MutableStateFlow("")
    val lawSearchQuery: StateFlow<String> = _lawSearchQuery.asStateFlow()

    private val _selectedLawField = MutableStateFlow<LegalField?>(null)
    val selectedLawField: StateFlow<LegalField?> = _selectedLawField.asStateFlow()

    private val _lawSearchResults = MutableStateFlow<List<LawArticle>>(emptyList())
    val lawSearchResults: StateFlow<List<LawArticle>> = _lawSearchResults.asStateFlow()

    private val _selectedLawArticle = MutableStateFlow<LawArticle?>(null)
    val selectedLawArticle: StateFlow<LawArticle?> = _selectedLawArticle.asStateFlow()

    // Cases Filters & Selection
    private val _caseStatusFilter = MutableStateFlow<CaseStatus?>(null)
    val caseStatusFilter: StateFlow<CaseStatus?> = _caseStatusFilter.asStateFlow()

    private val _caseSearchQuery = MutableStateFlow("")
    val caseSearchQuery: StateFlow<String> = _caseSearchQuery.asStateFlow()

    private val _selectedCaseDetail = MutableStateFlow<CaseEntity?>(null)
    val selectedCaseDetail: StateFlow<CaseEntity?> = _selectedCaseDetail.asStateFlow()

    val selectedCaseDocuments: StateFlow<List<DocumentEntity>> = _selectedCaseDetail
        .flatMapLatest { caseItem ->
            if (caseItem == null) flowOf(emptyList()) else repository.observeDocumentsByCase(caseItem.id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val selectedCaseConversations: StateFlow<List<ConversationEntity>> = _selectedCaseDetail
        .flatMapLatest { caseItem ->
            if (caseItem == null) flowOf(emptyList()) else repository.observeConversationsByCase(caseItem.id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    // Contract Analysis Detail
    private val _selectedAnalysisId = MutableStateFlow<String?>(null)
    val selectedAnalysisFindings: StateFlow<List<ContractFindingEntity>> = _selectedAnalysisId
        .flatMapLatest { id ->
            if (id == null) flowOf(emptyList()) else repository.observeFindingsForAnalysis(id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    private val _isAnalyzingContract = MutableStateFlow(false)
    val isAnalyzingContract: StateFlow<Boolean> = _isAnalyzingContract.asStateFlow()

    private val _isGeneratingDocument = MutableStateFlow(false)
    val isGeneratingDocument: StateFlow<Boolean> = _isGeneratingDocument.asStateFlow()

    // Dialogs & Modals
    private val _showNewCaseDialog = MutableStateFlow(false)
    val showNewCaseDialog: StateFlow<Boolean> = _showNewCaseDialog.asStateFlow()

    private val _showNewDeadlineDialog = MutableStateFlow(false)
    val showNewDeadlineDialog: StateFlow<Boolean> = _showNewDeadlineDialog.asStateFlow()

    private val _showSecurityDialog = MutableStateFlow(false)
    val showSecurityDialog: StateFlow<Boolean> = _showSecurityDialog.asStateFlow()

    private val _isVaultUnlocked = MutableStateFlow(true)
    val isVaultUnlocked: StateFlow<Boolean> = _isVaultUnlocked.asStateFlow()

    // Feedback message
    private val _snackBarMessage = MutableStateFlow<String?>(null)
    val snackBarMessage: StateFlow<String?> = _snackBarMessage.asStateFlow()

    init {
        viewModelScope.launch {
            repository.seedNormativeCatalogIfNeeded()
            loadAllLaws()
            initializeDefaultChat()
            syncAuthenticatedUserAndCloud()
        }
    }

    private fun syncAuthenticatedUserAndCloud() {
        val firebaseUser = Firebase.auth.currentUser
        if (firebaseUser == null || currentUserId.isBlank()) return

        viewModelScope.launch {
            val synced = repository.syncUserProfile(
                uid = firebaseUser.uid,
                nombre = firebaseUser.displayName ?: "Profesional LexiaPy",
                email = firebaseUser.email ?: "usuario@lexiapy.py",
                rol = _platformRole.value.label
            )
            _platformRole.value = PlatformRole.entries.firstOrNull {
                it.label.equals(synced.rol, ignoreCase = true)
            } ?: PlatformRole.ABOGADO
            repository.recordAudit(
                userId = firebaseUser.uid,
                accion = "INICIO_SESION",
                modulo = "AUTENTICACION",
                detalle = "Sesión Google verificada (${synced.email}) • Rol: ${synced.rol}"
            )
        }

        // Real-time Firestore listeners guarded against CancellationException
        observeRemoteStream(repository.observeRemoteClients()) { repository.cacheRemoteClients(it) }
        observeRemoteStream(repository.observeRemoteCases()) { repository.cacheRemoteCases(it) }
        observeRemoteStream(repository.observeRemoteDocuments()) { repository.cacheRemoteDocuments(it) }
        observeRemoteStream(repository.observeRemoteEvents()) { repository.cacheRemoteEvents(it) }
    }

    private fun <T> observeRemoteStream(
        flow: kotlinx.coroutines.flow.Flow<List<T>>?,
        onItems: suspend (List<T>) -> Unit
    ) {
        if (flow == null) return
        viewModelScope.launch {
            flow.catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val root = firestoreError ?: error
                Log.w(VM_TAG, "Cloud sync stream error: ${root.message}")
            }.collect { items ->
                onItems(items)
            }
        }
    }

    private fun initializeDefaultChat() {
        val welcomeMsg = ChatMessage(
            id = "welcome-01",
            isFromUser = false,
            text = """
            ¡Saludos! Soy LexiaPy, tu Asistente Jurídico Inteligente especializado en la legislación vigente de la República del Paraguay.
            
            Consulto la Constitución Nacional de 1992, Códigos vigentes (Civil, Procesal Civil, Penal, Procesal Penal, Laboral, Niñez y Adolescencia), Ley 6534/20 y criterios de la Corte Suprema de Justicia mediante motor IA y RAG jurídico.
            
            Aviso: La IA asiste y no reemplaza el criterio profesional del abogado.
            """.trimIndent(),
            suggestedFollowUps = listOf(
                "¿Cómo se computa el plazo para contestar demanda ordinaria (Art. 145 y 396 CPC)?",
                "Explicar indemnización por despido injustificado (Art. 91 Ley 213/93)",
                "Requisitos de protección de datos personales (Ley 6534/20)",
                "¿Cómo solicitar retención salarial por asistencia alimentaria (Art. 93 CNA)?"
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

    fun setPlatformRole(role: PlatformRole) {
        _platformRole.value = role
        if (role == PlatformRole.CLIENTE) {
            _userProfile.value = UserProfile.CIUDADANO
        }
        viewModelScope.launch {
            repository.recordAudit(
                userId = currentUserId,
                accion = "CAMBIO_ROL_VISTA",
                modulo = "SEGURIDAD_RBAC",
                detalle = "Rol activo en interfaz: ${role.label}"
            )
        }
        showFeedback("Vista de rol: ${role.label} (${role.permissionsSummary})")
    }

    fun toggleDarkTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

    // --- Chat Jurídico IA, RAG Híbrido, TTS & Verificación (HU-001, HU-002) ---
    fun onChatInputChanged(text: String) {
        _chatInputText.value = text
    }

    fun selectLinkedChatCase(caseId: String?) {
        _linkedChatCaseId.value = caseId
        val linked = cases.value.firstOrNull { it.id == caseId }
        if (linked != null) {
            val mappedFuero = LegalField.entries.firstOrNull { it.name == linked.legalField }?.displayName
            if (!mappedFuero.isNullOrBlank()) {
                _selectedFuero.value = mappedFuero
            }
        }
    }

    fun selectAnalysisOption(option: AnalysisOption) {
        _selectedAnalysisOption.value = option
    }

    fun selectFuero(fuero: String) {
        _selectedFuero.value = fuero
    }

    fun toggleTemporaryChat() {
        val next = !_isTemporaryChat.value
        _isTemporaryChat.value = next
        if (next) {
            startNewConversation(keepTemporaryFlag = true)
            showFeedback("Chat temporal activado: esta sesión no se archivará en el historial ni auditoría.")
        } else {
            showFeedback("Chat temporal desactivado.")
        }
    }

    fun toggleStructuredMode() {
        val next = !_isStructuredMode.value
        _isStructuredMode.value = next
        showFeedback(
            if (next) "Dictamen estructurado activado (respuesta en secciones jurídicas)."
            else "Modo conversación continua activado."
        )
    }

    fun startNewConversation(keepTemporaryFlag: Boolean = false) {
        chatStreamJob?.cancel()
        _isChatGenerating.value = false
        stopSpeech()
        _pendingAttachment.value = null
        if (!keepTemporaryFlag) {
            _isTemporaryChat.value = false
        }
        initializeDefaultChat()
    }

    fun clearPendingAttachment() {
        _pendingAttachment.value = null
    }

    fun attachDeviceImage(context: Context, uri: Uri) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val resolver = context.contentResolver
                    val name = queryDisplayName(context, uri) ?: "imagen_${System.currentTimeMillis()}.jpg"
                    val raw = resolver.openInputStream(uri)?.use { it.readBytes() }
                        ?: error("No se pudo abrir la imagen seleccionada.")
                    val decoded = BitmapFactory.decodeByteArray(raw, 0, raw.size)
                        ?: error("El archivo no es una imagen válida.")
                    val scaled = scaleBitmapIfNeeded(decoded, maxDimension = 1600)
                    PendingChatAttachment(
                        name = name,
                        imageBitmap = scaled,
                        mimeType = resolver.getType(uri) ?: "image/jpeg"
                    )
                }
            }
            result.onSuccess { attachment ->
                _pendingAttachment.value = attachment
                showFeedback("Imagen adjuntada: ${attachment.name}")
            }.onFailure { err ->
                showFeedback("No se pudo adjuntar la imagen: ${err.localizedMessage}")
            }
        }
    }

    fun attachStorageDocument(context: Context, uri: Uri) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val resolver = context.contentResolver
                    val mime = resolver.getType(uri) ?: "application/octet-stream"
                    val imported = DocumentFileHelper.importDocumentFromUri(context, uri).getOrThrow()
                    val fileBytes = java.io.File(imported.localFilePath).takeIf { it.exists() && it.length() <= 15_000_000L }?.readBytes()
                    PendingChatAttachment(
                        name = imported.displayName,
                        textContent = imported.extractedText,
                        binaryBytes = if (imported.docType == "PDF") fileBytes else null,
                        mimeType = if (imported.docType == "PDF") "application/pdf" else mime
                    )
                }
            }
            result.onSuccess { attachment ->
                _pendingAttachment.value = attachment
                showFeedback("Documento adjuntado: ${attachment.name}")
            }.onFailure { err ->
                showFeedback("No se pudo adjuntar el documento: ${err.localizedMessage}")
            }
        }
    }

    fun sendChatMessage(overrideText: String? = null) {
        val currentAttachment = _pendingAttachment.value
        val rawText = (overrideText ?: _chatInputText.value).trim()
        val prompt = rawText.ifBlank {
            if (currentAttachment != null) "Analiza jurídicamente el archivo adjunto: ${currentAttachment.name}" else ""
        }
        if (prompt.isBlank() || _isChatGenerating.value) return

        val currentFuero = _selectedFuero.value
        val activeOption = _selectedAnalysisOption.value
        val isStructured = _isStructuredMode.value
        val isTemp = _isTemporaryChat.value

        val userMessage = ChatMessage(
            id = UUID.randomUUID().toString(),
            isFromUser = true,
            text = prompt,
            fuero = currentFuero,
            analysisMode = activeOption.label,
            attachmentName = currentAttachment?.name
        )
        val streamingId = UUID.randomUUID().toString()
        val placeholderAiMessage = ChatMessage(
            id = streamingId,
            isFromUser = false,
            text = if (isStructured) "Estructurando dictamen jurídico paraguayo..." else "Recuperando fuentes normativas y procesando consulta...",
            fuero = currentFuero,
            analysisMode = activeOption.label,
            modelUsed = activeOption.queryMode.modelLabel
        )

        val priorHistory = _chatMessages.value
            .filter { it.id != "welcome-01" && !it.isError }
            .map { it.isFromUser to it.text }

        _chatMessages.value = _chatMessages.value + userMessage + placeholderAiMessage
        if (overrideText == null) {
            _chatInputText.value = ""
        }
        _pendingAttachment.value = null
        _isChatGenerating.value = true

        val linkedCase = cases.value.firstOrNull { it.id == _linkedChatCaseId.value }
        val isPro = _userProfile.value == UserProfile.ABOGADO

        chatStreamJob?.cancel()
        chatStreamJob = viewModelScope.launch {
            if (isStructured) {
                val structuredRes = repository.generateStructuredLegalResponse(
                    prompt = prompt,
                    fuero = currentFuero,
                    analysisOption = activeOption,
                    isProfessionalProfile = isPro,
                    linkedCase = linkedCase
                )
                structuredRes.onSuccess { (answer, citations) ->
                    val formatted = buildString {
                        appendLine(answer.titulo)
                        appendLine()
                        appendLine(answer.resumenEjecutivo)
                        if (answer.normativaAplicable.isNotEmpty()) {
                            appendLine()
                            appendLine("Normativa aplicable:")
                            answer.normativaAplicable.forEach { appendLine("• $it") }
                        }
                        appendLine()
                        appendLine(answer.analisisJuridico)
                        appendLine()
                        appendLine(answer.advertenciaAcademica)
                    }.trim()
                    updateMessageById(streamingId) {
                        it.copy(
                            text = formatted,
                            citations = citations,
                            isStructured = true,
                            structuredAnswer = answer,
                            modelUsed = "Gemini 3.8 Flash · Dictamen JSON",
                            isError = false
                        )
                    }
                    _isChatGenerating.value = false
                    if (!isTemp) {
                        repository.recordAudit(
                            userId = currentUserId,
                            accion = "DICTAMEN_ESTRUCTURADO",
                            modulo = "CHAT_IA",
                            detalle = "Dictamen (${activeOption.label} · $currentFuero): '${prompt.take(50)}'"
                        )
                    }
                }.onFailure { err ->
                    val errMsg = err.localizedMessage ?: "No se pudo generar el dictamen estructurado."
                    updateMessageById(streamingId) { it.copy(text = errMsg, isError = true) }
                    _isChatGenerating.value = false
                    showFeedback(errMsg)
                }
            } else {
                repository.streamAdvancedLegalResponse(
                    prompt = prompt,
                    fuero = currentFuero,
                    analysisOption = activeOption,
                    isProfessionalProfile = isPro,
                    conversationHistory = priorHistory,
                    linkedCase = linkedCase,
                    attachment = currentAttachment
                ).collect { event ->
                    when (event) {
                        is LegalStreamEvent.Chunk -> {
                            updateMessageById(streamingId) {
                                it.copy(
                                    text = event.accumulatedText,
                                    citations = event.citations,
                                    thinkingSummary = event.thinkingText.takeIf { t -> t.isNotBlank() },
                                    modelUsed = event.modelLabel.ifBlank { it.modelUsed },
                                    isError = false
                                )
                            }
                        }

                        is LegalStreamEvent.Completed -> {
                            updateMessageById(streamingId) {
                                it.copy(
                                    text = event.finalText,
                                    citations = event.citations,
                                    isDraftTemplate = event.isDraft,
                                    thinkingSummary = event.thinkingText.takeIf { t -> t.isNotBlank() },
                                    modelUsed = event.modelLabel.ifBlank { it.modelUsed },
                                    isError = false
                                )
                            }
                            _isChatGenerating.value = false
                            if (!isTemp) {
                                repository.recordAudit(
                                    userId = currentUserId,
                                    accion = "CONSULTA_IA",
                                    modulo = "CHAT_IA",
                                    detalle = "Consulta (${activeOption.label} · $currentFuero): '${prompt.take(50)}'"
                                )
                            }
                        }

                        is LegalStreamEvent.Error -> {
                            updateMessageById(streamingId) {
                                it.copy(
                                    text = event.message,
                                    isError = true
                                )
                            }
                            _isChatGenerating.value = false
                            showFeedback(event.message)
                        }
                    }
                }
            }
        }
    }

    fun toggleSpeechForMessage(messageId: String, text: String) {
        val current = _ttsState.value
        if (current.activeMessageId == messageId && (current.isPlaying || current.isLoading)) {
            ttsPlayer.stop()
            _ttsState.value = TtsPlaybackState()
            return
        }
        viewModelScope.launch {
            _ttsState.value = TtsPlaybackState(
                activeMessageId = messageId,
                isLoading = true,
                isPlaying = false
            )
            val res = repository.synthesizeLegalSpeech(text)
            res.onSuccess { audio ->
                _ttsState.value = TtsPlaybackState(
                    activeMessageId = messageId,
                    isLoading = false,
                    isPlaying = true
                )
                ttsPlayer.play(audio) {
                    _ttsState.value = TtsPlaybackState()
                }
            }.onFailure { err ->
                _ttsState.value = TtsPlaybackState()
                showFeedback(err.localizedMessage ?: "No se pudo sintetizar el audio con Gemini TTS.")
            }
        }
    }

    fun stopSpeech() {
        ttsPlayer.stop()
        _ttsState.value = TtsPlaybackState()
    }

    fun verifyMessageCitations(message: ChatMessage) {
        viewModelScope.launch {
            val norms = normativas.value.ifEmpty { ParaguayanLawData.seedNormativas }
            val juris = jurisprudencias.value.ifEmpty { ParaguayanLawData.seedJurisprudencias }
            val linkedDocs = allDocuments.value.filter { it.expedienteId == _linkedChatCaseId.value }
            val results = CitationVerificationService.verifyCitations(
                responseText = message.text,
                groundingSources = message.citations,
                normativas = norms,
                jurisprudencias = juris,
                caseDocuments = linkedDocs
            )
            _citationVerificationState.value = CitationVerificationDialogState(
                messageId = message.id,
                modelUsed = message.modelUsed.ifBlank { "Gemini 3.8 Flash" },
                items = results
            )
            repository.recordAudit(
                userId = currentUserId,
                accion = "VERIFICACION_CITA",
                modulo = "CHAT_IA",
                detalle = "Verificación de ${results.size} cita(s) en respuesta ${message.id.take(8)}"
            )
        }
    }

    fun dismissCitationVerification() {
        _citationVerificationState.value = null
    }

    fun reportCitationIssue(item: VerifiedCitationItem, reason: String) {
        viewModelScope.launch {
            repository.recordAudit(
                userId = currentUserId,
                accion = "REPORTE_CITA",
                modulo = "CHAT_IA",
                detalle = "Reporte de cita '${item.detectedReference.take(80)}' (${item.status.label}): ${reason.take(200)}"
            )
            showFeedback("Reporte registrado en Auditoría para revisión.")
        }
    }

    fun saveMessageAsDraft(message: ChatMessage) {
        if (!canEditData()) return
        viewModelScope.launch {
            val firstLine = message.text.lineSequence().firstOrNull().orEmpty().trim().take(100)
                .ifBlank { "Borrador desde Chat IA" }
            val targetCaseId = _linkedChatCaseId.value ?: cases.value.firstOrNull()?.id ?: "general"
            repository.createDraftFromChat(
                caseId = targetCaseId,
                title = firstLine,
                content = message.text,
                userId = currentUserId
            )
            showFeedback("Borrador guardado en Documentos (requiere revisión profesional).")
        }
    }

    fun createDeadlineFromChat(
        context: Context,
        title: String,
        days: Int,
        isFatal: Boolean
    ) {
        val linkedCase = cases.value.firstOrNull { it.id == _linkedChatCaseId.value }
        createNewDeadline(
            context = context,
            caseId = linkedCase?.id ?: "general",
            caseTitle = linkedCase?.title ?: "Desde Consulta Chat IA",
            title = title.ifBlank { "Plazo procesal desde Asistente IA" },
            description = "Generado desde Asistente Jurídico (${_selectedFuero.value})",
            eventType = JudicialEventType.PLAZO_PROCESAL,
            businessDays = days,
            isFatal = isFatal,
            reminderDaysBefore = if (days <= 2) 1 else 2,
            reminderHour = 8
        )
    }

    private fun updateMessageById(id: String, transform: (ChatMessage) -> ChatMessage) {
        _chatMessages.value = _chatMessages.value.map { msg ->
            if (msg.id == id) transform(msg) else msg
        }
    }

    fun saveConversationToCase(caseId: String, customTitle: String) {
        val conversationMessages = _chatMessages.value.filter { it.id != "welcome-01" && !it.isError }
        if (conversationMessages.isEmpty()) {
            showFeedback("No hay mensajes en la consulta para guardar.")
            return
        }
        viewModelScope.launch {
            val title = customTitle.ifBlank {
                conversationMessages.firstOrNull { it.isFromUser }?.text?.take(60) ?: "Consulta Jurídica"
            }
            val result = repository.saveConsultationToCase(
                caseId = caseId,
                userId = currentUserId,
                title = title,
                chatMessages = conversationMessages
            )
            if (result.isSuccess) {
                showFeedback("Consulta guardada en el expediente seleccionado")
            } else {
                showFeedback("Guardado local completado; pendiente sincronización en la nube")
            }
        }
    }

    fun observeConversationMessages(convId: String) = repository.observeMessagesByConversation(convId)

    private fun queryDisplayName(context: Context, uri: Uri): String? {
        return runCatching {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (idx >= 0) cursor.getString(idx) else null
                } else null
            }
        }.getOrNull()
    }

    private fun scaleBitmapIfNeeded(bitmap: Bitmap, maxDimension: Int): Bitmap {
        val w = bitmap.width
        val h = bitmap.height
        if (w <= maxDimension && h <= maxDimension) return bitmap
        val ratio = maxDimension.toFloat() / maxOf(w, h).toFloat()
        return Bitmap.createScaledBitmap(
            bitmap,
            (w * ratio).toInt().coerceAtLeast(1),
            (h * ratio).toInt().coerceAtLeast(1),
            true
        )
    }

    // --- Law Search ---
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

    // --- Clients / CRM ---
    fun saveClient(
        id: String? = null,
        nombre: String,
        apellido: String,
        documento: String,
        telefono: String,
        email: String,
        direccion: String,
        tipoCliente: String,
        honorariosGs: Long,
        estadoCrm: String
    ) {
        if (!canEditData()) return
        viewModelScope.launch {
            val client = ClientEntity(
                id = id ?: UUID.randomUUID().toString(),
                nombre = nombre.trim(),
                apellido = apellido.trim(),
                documento = documento.trim(),
                telefono = telefono.trim(),
                email = email.trim(),
                direccion = direccion.trim(),
                tipoCliente = tipoCliente,
                honorariosGs = honorariosGs.coerceAtLeast(0L),
                estadoCrm = estadoCrm
            )
            val res = repository.saveClient(client, isUpdate = id != null)
            showFeedback(if (res.isSuccess) "Cliente guardado: ${client.nombre} ${client.apellido}" else "Cliente guardado localmente (error nube)")
        }
    }

    fun deleteClient(client: ClientEntity) {
        if (!canEditData()) return
        viewModelScope.launch {
            repository.deleteClient(client)
            showFeedback("Cliente eliminado")
        }
    }

    // --- Case Management (HU-003) ---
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
        if (!canEditData()) return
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
        clientId: String,
        clientName: String,
        counterparty: String,
        field: LegalField,
        status: CaseStatus,
        notes: String
    ) {
        if (!canEditData()) return
        viewModelScope.launch {
            val hash = SecurityManager.generateSha256Checksum("$caseNumber-$title-$clientName-${System.currentTimeMillis()}")
            val newCase = CaseEntity(
                id = UUID.randomUUID().toString(),
                caseNumber = caseNumber.ifBlank { "EXP-${cases.value.size + 1}/2026" },
                title = title.trim(),
                description = notes.trim(),
                court = court.ifBlank { "Juzgado de Primera Instancia - Capital" },
                secretary = secretary.ifBlank { "Secretaría N° 1" },
                judge = judge.ifBlank { "A designar" },
                clientId = clientId,
                clientName = clientName.trim(),
                counterpartyName = counterparty.ifBlank { "A determinar" },
                legalField = field.name,
                status = status.name,
                isEncrypted = true,
                encryptionHash = hash,
                notes = notes.trim(),
                documentsCount = 0,
                openedAt = System.currentTimeMillis(),
                lastUpdated = System.currentTimeMillis()
            )
            val res = repository.addCase(newCase)
            _showNewCaseDialog.value = false
            showFeedback(
                if (res.isSuccess) "Expediente registrado y sincronizado"
                else "Expediente guardado localmente"
            )
        }
    }

    fun closeCase(caseEntity: CaseEntity) {
        if (!canEditData()) return
        if (caseEntity.status == CaseStatus.CONCLUIDO.name) {
            showFeedback("Este expediente ya se encuentra concluido.")
            return
        }
        viewModelScope.launch {
            val closed = caseEntity.copy(
                status = CaseStatus.CONCLUIDO.name,
                closedAt = System.currentTimeMillis(),
                lastUpdated = System.currentTimeMillis()
            )
            repository.updateCase(closed)
            if (_selectedCaseDetail.value?.id == closed.id) {
                _selectedCaseDetail.value = closed
            }
            showFeedback("Expediente cerrado como Concluido")
        }
    }

    fun deleteCase(caseEntity: CaseEntity) {
        if (!canEditData()) return
        viewModelScope.launch {
            repository.deleteCase(caseEntity)
            if (_selectedCaseDetail.value?.id == caseEntity.id) {
                _selectedCaseDetail.value = null
            }
            showFeedback("Expediente eliminado")
        }
    }

    // --- Documents & Versioning (HU-004, HU-005, HU-006) ---
    fun attachDocumentToCase(context: Context, caseId: String, uri: Uri) {
        if (!canEditData()) return
        viewModelScope.launch {
            val importedResult = DocumentFileHelper.importDocumentFromUri(context, uri)
            importedResult.onSuccess { imported ->
                val doc = DocumentEntity(
                    id = UUID.randomUUID().toString(),
                    expedienteId = caseId,
                    nombre = imported.displayName,
                    tipo = imported.docType,
                    version = 1,
                    archivoUrl = imported.localFilePath,
                    contenido = imported.extractedText,
                    estadoRevision = DocumentReviewStatus.ADJUNTO_ORIGINAL.name,
                    sha256Hash = imported.sha256Hash
                )
                repository.saveDocument(doc, isUpdate = false)
                showFeedback("Adjunto guardado (${imported.docType}): ${imported.displayName}")
            }.onFailure { err ->
                showFeedback("No se pudo adjuntar el archivo: ${err.localizedMessage}")
            }
        }
    }

    fun generateDocumentFromTemplate(
        caseEntity: CaseEntity,
        template: TemplateEntity,
        variables: Map<String, String>,
        customName: String,
        useAiRefinement: Boolean
    ) {
        if (!canEditData()) return
        viewModelScope.launch {
            _isGeneratingDocument.value = true
            val rendered = repository.renderTemplate(template, variables)
            val finalContent = if (useAiRefinement) {
                val aiRes = repository.refineDocumentWithAi(template.nombre, rendered, caseEntity)
                aiRes.getOrElse {
                    showFeedback("Plantilla base generada (IA no disponible: ${it.localizedMessage})")
                    rendered
                }
            } else {
                rendered
            }

            val docName = customName.ifBlank { "${template.nombre} - ${caseEntity.caseNumber}" }
            val hash = SecurityManager.generateSha256Checksum("$docName-$finalContent-${System.currentTimeMillis()}")
            val doc = DocumentEntity(
                id = UUID.randomUUID().toString(),
                expedienteId = caseEntity.id,
                nombre = docName,
                tipo = template.tipo,
                version = 1,
                archivoUrl = "",
                contenido = finalContent,
                estadoRevision = DocumentReviewStatus.BORRADOR_IA.name,
                sha256Hash = hash
            )
            repository.saveDocument(doc, isUpdate = false)
            _isGeneratingDocument.value = false
            showFeedback("Borrador generado (requiere revisión profesional)")
        }
    }

    fun createNewDocumentVersion(baseDoc: DocumentEntity, editedContent: String) {
        if (!canEditData()) return
        viewModelScope.launch {
            val res = repository.createDocumentVersion(baseDoc, editedContent)
            if (res.isSuccess) {
                showFeedback("Nueva versión v${baseDoc.version + 1} guardada")
            } else {
                showFeedback("Error al guardar versión: ${res.exceptionOrNull()?.localizedMessage}")
            }
        }
    }

    fun restoreDocumentVersion(versionDoc: DocumentEntity, latestVersionNumber: Int) {
        if (!canEditData()) return
        viewModelScope.launch {
            val restored = versionDoc.copy(
                id = UUID.randomUUID().toString(),
                version = latestVersionNumber + 1,
                estadoRevision = DocumentReviewStatus.BORRADOR_IA.name,
                sha256Hash = SecurityManager.generateSha256Checksum("${versionDoc.contenido}-RESTORED-${System.currentTimeMillis()}"),
                createdAt = System.currentTimeMillis()
            )
            repository.saveDocument(restored, isUpdate = false)
            showFeedback("Versión v${versionDoc.version} restaurada como v${restored.version}")
        }
    }

    fun approveDocument(doc: DocumentEntity) {
        if (!canEditData()) return
        viewModelScope.launch {
            repository.approveDocument(doc)
            showFeedback("Documento marcado como Revisado / Aprobado")
        }
    }

    fun deleteDocument(doc: DocumentEntity) {
        if (!canEditData()) return
        viewModelScope.launch {
            repository.deleteDocument(doc)
            showFeedback("Documento eliminado")
        }
    }

    fun exportDocumentPdf(context: Context, doc: DocumentEntity) {
        try {
            val bytes = DocumentExporter.generateBinaryPdfBytes(
                title = doc.nombre,
                bodyText = doc.contenido.ifBlank { "Documento sin contenido textual extraído (${doc.tipo})." }
            )
            val safeName = doc.nombre.replace(Regex("[^a-zA-Z0-9._-]"), "_").take(40) + ".pdf"
            DocumentExporter.shareBinaryExport(context, bytes, doc.nombre, safeName, "application/pdf")
            viewModelScope.launch {
                repository.recordAudit(currentUserId, "EXPORTAR_PDF", "DOCUMENTOS", "Exportado PDF: ${doc.nombre}")
            }
        } catch (e: Exception) {
            showFeedback("Error al exportar PDF: ${e.localizedMessage}")
        }
    }

    fun exportDocumentDocx(context: Context, doc: DocumentEntity) {
        try {
            val bytes = DocumentExporter.generateBinaryDocxBytes(
                title = doc.nombre,
                bodyText = doc.contenido.ifBlank { "Documento sin contenido textual extraído (${doc.tipo})." }
            )
            val safeName = doc.nombre.replace(Regex("[^a-zA-Z0-9._-]"), "_").take(40) + ".docx"
            DocumentExporter.shareBinaryExport(
                context,
                bytes,
                doc.nombre,
                safeName,
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
            )
            viewModelScope.launch {
                repository.recordAudit(currentUserId, "EXPORTAR_DOCX", "DOCUMENTOS", "Exportado DOCX: ${doc.nombre}")
            }
        } catch (e: Exception) {
            showFeedback("Error al exportar DOCX: ${e.localizedMessage}")
        }
    }

    // --- Contract Analysis (HU-009, HU-010) ---
    fun selectAnalysis(analysisId: String?) {
        _selectedAnalysisId.value = analysisId
    }

    fun analyzeContractText(documentId: String, documentName: String, contractText: String) {
        if (_isAnalyzingContract.value) return
        viewModelScope.launch {
            _isAnalyzingContract.value = true
            val res = repository.analyzeAndSaveContract(documentId, documentName, contractText)
            _isAnalyzingContract.value = false
            res.onSuccess { (analysis, findings) ->
                _selectedAnalysisId.value = analysis.id
                showFeedback("Análisis completado: Riesgo ${analysis.riesgoGeneral} (${findings.size} hallazgos)")
            }.onFailure { err ->
                showFeedback("Error en análisis contractual: ${err.localizedMessage}")
            }
        }
    }

    fun analyzeContractFromUri(context: Context, caseId: String, uri: Uri) {
        viewModelScope.launch {
            val imported = DocumentFileHelper.importDocumentFromUri(context, uri)
            imported.onSuccess { file ->
                val doc = DocumentEntity(
                    id = UUID.randomUUID().toString(),
                    expedienteId = caseId,
                    nombre = file.displayName,
                    tipo = file.docType,
                    version = 1,
                    archivoUrl = file.localFilePath,
                    contenido = file.extractedText,
                    estadoRevision = DocumentReviewStatus.ADJUNTO_ORIGINAL.name,
                    sha256Hash = file.sha256Hash
                )
                repository.saveDocument(doc, isUpdate = false)
                if (file.docType == "PDF") {
                    showFeedback("PDF adjuntado (${file.pageCount} pág.). Para análisis automático pegue el texto o suba un DOCX/TXT.")
                } else {
                    analyzeContractText(doc.id, file.displayName, file.extractedText)
                }
            }.onFailure { err ->
                showFeedback("No se pudo leer el contrato: ${err.localizedMessage}")
            }
        }
    }

    fun markContractReviewed(analysis: ContractAnalysisEntity) {
        if (!canEditData()) return
        viewModelScope.launch {
            repository.markContractReviewed(analysis)
            showFeedback("Análisis contractual aprobado por el abogado")
        }
    }

    // --- Deadlines & Alerts (HU-007, HU-008) ---
    fun openNewDeadlineDialog() {
        if (!canEditData()) return
        _showNewDeadlineDialog.value = true
    }

    fun closeNewDeadlineDialog() {
        _showNewDeadlineDialog.value = false
    }

    fun createNewDeadline(
        context: Context,
        caseId: String,
        caseTitle: String,
        title: String,
        description: String,
        eventType: JudicialEventType,
        businessDays: Int,
        isFatal: Boolean,
        reminderDaysBefore: Int,
        reminderHour: Int
    ) {
        if (!canEditData()) return
        viewModelScope.launch {
            val safeDays = businessDays.coerceAtLeast(0)
            val dueDateMillis = System.currentTimeMillis() + (safeDays * 24 * 3600 * 1000L)
            val deadline = DeadlineEntity(
                id = UUID.randomUUID().toString(),
                caseId = caseId.ifBlank { "general" },
                caseTitle = caseTitle.ifBlank { "Expediente General" },
                title = title.trim(),
                description = description.trim(),
                eventType = eventType.name,
                dueDateMillis = dueDateMillis,
                businessDaysRemaining = safeDays,
                isFatal = isFatal,
                isCompleted = false,
                reminderDaysBefore = reminderDaysBefore.coerceIn(0, 90),
                alertSent = false,
                reminderHour = reminderHour.coerceIn(0, 23)
            )
            repository.addDeadline(deadline)
            _showNewDeadlineDialog.value = false

            if (safeDays <= deadline.reminderDaysBefore) {
                val sent = NotificationHelper.sendDeadlineNotification(
                    context = context,
                    notificationId = deadline.id.hashCode(),
                    title = "LexiaPy: ${eventType.label} en $safeDays día(s)",
                    body = "${deadline.title} — ${deadline.caseTitle}"
                )
                if (sent) {
                    repository.markDeadlineAlertSent(
                        deadline,
                        currentUserId,
                        "Notificación enviada: ${deadline.title} ($safeDays días)"
                    )
                }
            }
            showFeedback("${eventType.label} agendada ($safeDays días • aviso ${deadline.reminderDaysBefore}d antes)")
        }
    }

    fun dispatchPendingAlerts(context: Context) {
        viewModelScope.launch {
            val pending = deadlines.value.filter { !it.isCompleted && !it.alertSent && it.businessDaysRemaining <= it.reminderDaysBefore }
            if (pending.isEmpty()) {
                showFeedback("No hay alertas próximas dentro del umbral configurado.")
                return@launch
            }
            var dispatched = 0
            pending.forEach { d ->
                val sent = NotificationHelper.sendDeadlineNotification(
                    context = context,
                    notificationId = d.id.hashCode(),
                    title = "Vencimiento próximo: ${d.title}",
                    body = "${d.caseTitle} • Faltan ${d.businessDaysRemaining} días hábiles"
                )
                if (sent) {
                    repository.markDeadlineAlertSent(d, currentUserId, "Alerta disparada: ${d.title}")
                    dispatched++
                }
            }
            if (dispatched > 0) {
                showFeedback("Se enviaron $dispatched notificación(es) del sistema.")
            } else {
                showFeedback("Active el permiso de notificaciones del sistema para recibir alertas.")
            }
        }
    }

    fun toggleDeadline(deadline: DeadlineEntity) {
        if (!canEditData()) return
        viewModelScope.launch {
            repository.toggleDeadlineCompleted(deadline)
            val stateText = if (deadline.isCompleted) "pendiente" else "cumplido"
            showFeedback("Evento marcado como $stateText")
        }
    }

    fun deleteDeadline(deadline: DeadlineEntity) {
        if (!canEditData()) return
        viewModelScope.launch {
            repository.deleteDeadline(deadline)
            showFeedback("Evento eliminado")
        }
    }

    // --- Security & MFA ---
    fun openSecurityDialog() {
        _showSecurityDialog.value = true
    }

    fun closeSecurityDialog() {
        _showSecurityDialog.value = false
    }

    fun verifyPinAndUnlockVault(pin: String): Boolean {
        val success = SecurityManager.verifyPin(pin)
        viewModelScope.launch {
            repository.recordAudit(
                userId = currentUserId,
                accion = if (success) "DESBLOQUEAR_BOVEDA" else "INTENTO_PIN_FALLIDO",
                modulo = "SEGURIDAD",
                detalle = if (success) "Bóveda judicial desbloqueada con PIN" else "Intento de PIN incorrecto"
            )
        }
        if (success) {
            _isVaultUnlocked.value = true
            showFeedback("Bóveda judicial desbloqueada")
        } else {
            showFeedback("PIN incorrecto (PIN inicial: 1234)")
        }
        return success
    }

    fun lockVault() {
        _isVaultUnlocked.value = false
        viewModelScope.launch {
            repository.recordAudit(currentUserId, "BLOQUEAR_BOVEDA", "SEGURIDAD", "Bóveda bloqueada manualmente")
        }
        showFeedback("Bóveda judicial bloqueada")
    }

    // --- Export Reports (Real Binary PDF & CSV Excel) ---
    fun exportExcel(context: Context) {
        val csvData = DocumentExporter.generateExcelCsv(cases.value, deadlines.value)
        DocumentExporter.shareExport(
            context = context,
            content = csvData,
            title = "Reporte_LexiaPy_Expedientes.csv",
            filename = "Reporte_LexiaPy_Expedientes.csv",
            mimeType = "text/csv"
        )
        viewModelScope.launch {
            repository.recordAudit(currentUserId, "EXPORTAR_CSV", "ANALITICA_BI", "Exportación consolidada CSV/Excel")
        }
    }

    fun exportPrintablePdf(context: Context) {
        try {
            val reportText = DocumentExporter.generatePrintableReportText(cases.value, deadlines.value)
            val pdfBytes = DocumentExporter.generateBinaryPdfBytes(
                title = "Informe Oficial de Gestión Judicial - LexiaPy",
                bodyText = reportText
            )
            DocumentExporter.shareBinaryExport(
                context = context,
                bytes = pdfBytes,
                title = "Informe_Judicial_LexiaPy.pdf",
                filename = "Informe_Judicial_LexiaPy.pdf",
                mimeType = "application/pdf"
            )
            viewModelScope.launch {
                repository.recordAudit(currentUserId, "EXPORTAR_INFORME_PDF", "ANALITICA_BI", "Informe binario PDF generado")
            }
        } catch (e: Exception) {
            showFeedback("Error al generar PDF: ${e.localizedMessage}")
        }
    }

    private fun canEditData(): Boolean {
        if (_platformRole.value == PlatformRole.CLIENTE) {
            showFeedback("Portal del Cliente activo en modo solo lectura.")
            return false
        }
        return true
    }

    fun showFeedback(message: String) {
        _snackBarMessage.value = message
    }

    fun clearFeedback() {
        _snackBarMessage.value = null
    }

    override fun onCleared() {
        super.onCleared()
        ttsPlayer.stop()
    }

    class Factory(
        private val application: Application,
        private val currentUserId: String
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(LexiaViewModel::class.java)) {
                return LexiaViewModel(application, currentUserId) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
