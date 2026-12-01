package com.example

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.security.NotificationHelper
import com.example.data.security.configureAppCheck
import com.example.ui.components.LexiaAppShell
import com.example.ui.components.SecurityDialog
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CalendarScreen
import com.example.ui.screens.CasesScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.LawSearchScreen
import com.example.ui.screens.signOutWithCredentialManager
import com.example.ui.theme.LexiaPyTheme
import com.example.ui.viewmodel.LexiaViewModel
import com.example.ui.viewmodel.ScreenDestination
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        NotificationHelper.ensureChannel(this)
        enableEdgeToEdge()
        setContent {
            var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }

            DisposableEffect(Unit) {
                val listener = FirebaseAuth.AuthStateListener { auth ->
                    currentUser = auth.currentUser
                }
                Firebase.auth.addAuthStateListener(listener)
                onDispose { Firebase.auth.removeAuthStateListener(listener) }
            }

            if (currentUser == null) {
                LexiaPyTheme(darkTheme = false) {
                    AuthScreen(
                        onAuthSuccess = {
                            currentUser = Firebase.auth.currentUser
                        }
                    )
                }
            } else {
                val uid = currentUser!!.uid
                val userEmail = currentUser?.email.orEmpty()
                val userName = currentUser?.displayName.orEmpty()
                val app = applicationContext as Application
                key(uid) {
                    val viewModel: LexiaViewModel = viewModel(
                        key = uid,
                        factory = LexiaViewModel.Factory(app, uid)
                    )
                    val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()

                    LexiaPyTheme(darkTheme = isDarkTheme) {
                        LexiaMainApp(
                            viewModel = viewModel,
                            userEmail = userEmail,
                            userName = userName
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LexiaMainApp(
    viewModel: LexiaViewModel,
    userEmail: String,
    userName: String
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
    val platformRole by viewModel.platformRole.collectAsStateWithLifecycle()
    val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()
    val isVaultUnlocked by viewModel.isVaultUnlocked.collectAsStateWithLifecycle()
    val snackBarMessage by viewModel.snackBarMessage.collectAsStateWithLifecycle()
    val showSecurityDialog by viewModel.showSecurityDialog.collectAsStateWithLifecycle()

    val cases by viewModel.cases.collectAsStateWithLifecycle()
    val clients by viewModel.clients.collectAsStateWithLifecycle()
    val deadlines by viewModel.deadlines.collectAsStateWithLifecycle()
    val alerts by viewModel.alerts.collectAsStateWithLifecycle()
    val allDocuments by viewModel.allDocuments.collectAsStateWithLifecycle()
    val contractAnalyses by viewModel.contractAnalyses.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackBarMessage) {
        snackBarMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearFeedback()
        }
    }

    BackHandler(enabled = currentScreen != ScreenDestination.CHAT) {
        viewModel.navigateTo(ScreenDestination.CHAT)
    }

    var globalSearchQuery by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {
        LexiaAppShell(
            currentScreen = currentScreen,
            userProfile = userProfile,
            isDarkTheme = isDarkTheme,
            isVaultUnlocked = isVaultUnlocked,
            alertsCount = alerts.size,
            searchValue = globalSearchQuery,
            onSearchValueChange = { globalSearchQuery = it },
            onSearchSubmit = { query ->
                if (query.isNotBlank()) {
                    viewModel.onLawSearchQueryChanged(query)
                    viewModel.navigateTo(ScreenDestination.LAWS)
                }
            },
            onNavigate = { viewModel.navigateTo(it) },
            onToggleProfile = { viewModel.toggleUserProfile() },
            onToggleDarkTheme = { viewModel.toggleDarkTheme() },
            onOpenSecurity = { viewModel.openSecurityDialog() },
            onOpenNotifications = { viewModel.navigateTo(ScreenDestination.CALENDAR) }
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                when (currentScreen) {
                ScreenDestination.CHAT -> {
                    val messages by viewModel.chatMessages.collectAsStateWithLifecycle()
                    val isGenerating by viewModel.isChatGenerating.collectAsStateWithLifecycle()
                    val inputText by viewModel.chatInputText.collectAsStateWithLifecycle()
                    val linkedCaseId by viewModel.linkedChatCaseId.collectAsStateWithLifecycle()
                    val savedConversations by viewModel.savedConversations.collectAsStateWithLifecycle()
                    val selectedAnalysisOption by viewModel.selectedAnalysisOption.collectAsStateWithLifecycle()
                    val selectedFuero by viewModel.selectedFuero.collectAsStateWithLifecycle()
                    val isTemporaryChat by viewModel.isTemporaryChat.collectAsStateWithLifecycle()
                    val isStructuredMode by viewModel.isStructuredMode.collectAsStateWithLifecycle()
                    val pendingAttachment by viewModel.pendingAttachment.collectAsStateWithLifecycle()
                    val ttsState by viewModel.ttsState.collectAsStateWithLifecycle()
                    val citationVerificationState by viewModel.citationVerificationState.collectAsStateWithLifecycle()

                    ChatScreen(
                        messages = messages,
                        isGenerating = isGenerating,
                        inputText = inputText,
                        userProfile = userProfile,
                        cases = cases,
                        linkedCaseId = linkedCaseId,
                        savedConversations = savedConversations,
                        selectedAnalysisOption = selectedAnalysisOption,
                        selectedFuero = selectedFuero,
                        isTemporaryChat = isTemporaryChat,
                        isStructuredMode = isStructuredMode,
                        pendingAttachment = pendingAttachment,
                        ttsState = ttsState,
                        citationVerificationState = citationVerificationState,
                        observeMessages = { convId -> viewModel.observeConversationMessages(convId) },
                        onSelectLinkedCase = { viewModel.selectLinkedChatCase(it) },
                        onSaveConsultation = { caseId, title -> viewModel.saveConversationToCase(caseId, title) },
                        onInputChanged = { viewModel.onChatInputChanged(it) },
                        onSendMessage = { viewModel.sendChatMessage(it) },
                        onSelectAnalysisOption = { viewModel.selectAnalysisOption(it) },
                        onSelectFuero = { viewModel.selectFuero(it) },
                        onToggleTemporaryChat = { viewModel.toggleTemporaryChat() },
                        onToggleStructuredMode = { viewModel.toggleStructuredMode() },
                        onNewConversation = { viewModel.startNewConversation() },
                        onAttachDeviceImage = { uri -> viewModel.attachDeviceImage(context, uri) },
                        onAttachStorageDocument = { uri -> viewModel.attachStorageDocument(context, uri) },
                        onClearAttachment = { viewModel.clearPendingAttachment() },
                        onToggleTts = { msgId, text -> viewModel.toggleSpeechForMessage(msgId, text) },
                        onVerifyCitations = { msg -> viewModel.verifyMessageCitations(msg) },
                        onDismissCitationVerification = { viewModel.dismissCitationVerification() },
                        onReportCitationIssue = { item, reason -> viewModel.reportCitationIssue(item, reason) },
                        onSaveMessageAsDraft = { msg -> viewModel.saveMessageAsDraft(msg) },
                        onCreateDeadlineFromChat = { title, days, isFatal ->
                            viewModel.createDeadlineFromChat(context, title, days, isFatal)
                        }
                    )
                }

                ScreenDestination.LAWS -> {
                    val laws by viewModel.lawSearchResults.collectAsStateWithLifecycle()
                    val searchQuery by viewModel.lawSearchQuery.collectAsStateWithLifecycle()
                    val selectedField by viewModel.selectedLawField.collectAsStateWithLifecycle()
                    val selectedArticle by viewModel.selectedLawArticle.collectAsStateWithLifecycle()

                    LawSearchScreen(
                        laws = laws,
                        searchQuery = searchQuery,
                        selectedField = selectedField,
                        selectedArticle = selectedArticle,
                        onSearchQueryChanged = { viewModel.onLawSearchQueryChanged(it) },
                        onFieldSelected = { viewModel.onLawFieldSelected(it) },
                        onSelectArticle = { viewModel.selectLawArticle(it) },
                        onAskAiAboutArticle = { prompt ->
                            viewModel.navigateTo(ScreenDestination.CHAT)
                            viewModel.sendChatMessage(prompt)
                        }
                    )
                }

                ScreenDestination.CASES -> {
                    val searchQuery by viewModel.caseSearchQuery.collectAsStateWithLifecycle()
                    val statusFilter by viewModel.caseStatusFilter.collectAsStateWithLifecycle()
                    val selectedCase by viewModel.selectedCaseDetail.collectAsStateWithLifecycle()
                    val showNewCaseDialog by viewModel.showNewCaseDialog.collectAsStateWithLifecycle()
                    val caseDocuments by viewModel.selectedCaseDocuments.collectAsStateWithLifecycle()
                    val caseConversations by viewModel.selectedCaseConversations.collectAsStateWithLifecycle()
                    val templates by viewModel.templates.collectAsStateWithLifecycle()
                    val selectedFindings by viewModel.selectedAnalysisFindings.collectAsStateWithLifecycle()
                    val isAnalyzingContract by viewModel.isAnalyzingContract.collectAsStateWithLifecycle()
                    val isGeneratingDocument by viewModel.isGeneratingDocument.collectAsStateWithLifecycle()

                    CasesScreen(
                        cases = cases,
                        clients = clients,
                        caseDocuments = caseDocuments,
                        caseConversations = caseConversations,
                        templates = templates,
                        contractAnalyses = contractAnalyses,
                        selectedFindings = selectedFindings,
                        isAnalyzingContract = isAnalyzingContract,
                        isGeneratingDocument = isGeneratingDocument,
                        searchQuery = searchQuery,
                        statusFilter = statusFilter,
                        selectedCase = selectedCase,
                        showNewCaseDialog = showNewCaseDialog,
                        onSearchChanged = { viewModel.onCaseSearchQueryChanged(it) },
                        onStatusFilterSelected = { viewModel.onCaseStatusFilterSelected(it) },
                        onSelectCase = { viewModel.selectCaseDetail(it) },
                        onOpenNewCaseDialog = { viewModel.openNewCaseDialog() },
                        onCloseNewCaseDialog = { viewModel.closeNewCaseDialog() },
                        onCreateCase = { caseNumber, title, court, secretary, judge, clientId, clientName, counterparty, field, status, notes ->
                            viewModel.createNewCase(
                                caseNumber = caseNumber,
                                title = title,
                                court = court,
                                secretary = secretary,
                                judge = judge,
                                clientId = clientId,
                                clientName = clientName,
                                counterparty = counterparty,
                                field = field,
                                status = status,
                                notes = notes
                            )
                        },
                        onCloseCase = { viewModel.closeCase(it) },
                        onDeleteCase = { viewModel.deleteCase(it) },
                        onSaveClient = { id, nombre, apellido, doc, tel, mail, dir, tipo, hon, crm ->
                            viewModel.saveClient(id, nombre, apellido, doc, tel, mail, dir, tipo, hon, crm)
                        },
                        onDeleteClient = { viewModel.deleteClient(it) },
                        onAttachDocument = { caseId, uri -> viewModel.attachDocumentToCase(context, caseId, uri) },
                        onGenerateDocument = { caseItem, tpl, vars, name, useAi ->
                            viewModel.generateDocumentFromTemplate(caseItem, tpl, vars, name, useAi)
                        },
                        onSaveDocumentVersion = { doc, content -> viewModel.createNewDocumentVersion(doc, content) },
                        onRestoreDocumentVersion = { doc, maxVer -> viewModel.restoreDocumentVersion(doc, maxVer) },
                        onApproveDocument = { viewModel.approveDocument(it) },
                        onDeleteDocument = { viewModel.deleteDocument(it) },
                        onExportDocPdf = { viewModel.exportDocumentPdf(context, it) },
                        onExportDocx = { viewModel.exportDocumentDocx(context, it) },
                        onSelectAnalysis = { viewModel.selectAnalysis(it) },
                        onAnalyzeContractText = { docId, docName, text ->
                            viewModel.analyzeContractText(docId, docName, text)
                        },
                        onMarkContractReviewed = { viewModel.markContractReviewed(it) }
                    )
                }

                ScreenDestination.CALENDAR -> {
                    val showNewDeadlineDialog by viewModel.showNewDeadlineDialog.collectAsStateWithLifecycle()

                    CalendarScreen(
                        deadlines = deadlines,
                        cases = cases,
                        alerts = alerts,
                        showNewDeadlineDialog = showNewDeadlineDialog,
                        onOpenNewDeadlineDialog = { viewModel.openNewDeadlineDialog() },
                        onCloseNewDeadlineDialog = { viewModel.closeNewDeadlineDialog() },
                        onCreateDeadline = { caseId, caseTitle, title, description, eventType, businessDays, isFatal, reminderDays, reminderHour ->
                            viewModel.createNewDeadline(
                                context = context,
                                caseId = caseId,
                                caseTitle = caseTitle,
                                title = title,
                                description = description,
                                eventType = eventType,
                                businessDays = businessDays,
                                isFatal = isFatal,
                                reminderDaysBefore = reminderDays,
                                reminderHour = reminderHour
                            )
                        },
                        onDispatchPendingAlerts = { viewModel.dispatchPendingAlerts(context) },
                        onToggleDeadline = { viewModel.toggleDeadline(it) },
                        onDeleteDeadline = { viewModel.deleteDeadline(it) }
                    )
                }

                ScreenDestination.ANALYTICS -> {
                    val auditLogs by viewModel.securityAuditLog.collectAsStateWithLifecycle()

                    AnalyticsScreen(
                        cases = cases,
                        clients = clients,
                        documents = allDocuments,
                        deadlines = deadlines,
                        alerts = alerts,
                        contractAnalyses = contractAnalyses,
                        auditLogs = auditLogs,
                        onExportExcel = { ctx -> viewModel.exportExcel(ctx) },
                        onExportPdf = { ctx -> viewModel.exportPrintablePdf(ctx) }
                    )
                }
            }
            }
        }
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        )
    }

    if (showSecurityDialog) {
        SecurityDialog(
            userEmail = userEmail,
            userName = userName,
            currentRole = platformRole,
            isVaultUnlocked = isVaultUnlocked,
            onSelectRole = { viewModel.setPlatformRole(it) },
            onDismiss = { viewModel.closeSecurityDialog() },
            onUnlockWithPin = { pin -> viewModel.verifyPinAndUnlockVault(pin) },
            onLockVault = { viewModel.lockVault() },
            onSignOut = {
                viewModel.closeSecurityDialog()
                signOutWithCredentialManager(credentialManager, scope)
            }
        )
    }
}
