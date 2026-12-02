package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.LexiaBottomNavigationBar
import com.example.ui.components.LexiaTopBar
import com.example.ui.components.SecurityDialog
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.CalendarScreen
import com.example.ui.screens.CasesScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.LawSearchScreen
import com.example.ui.theme.LexiaPyTheme
import com.example.ui.viewmodel.LexiaViewModel
import com.example.ui.viewmodel.ScreenDestination

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: LexiaViewModel = viewModel()
            val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()

            LexiaPyTheme(darkTheme = isDarkTheme) {
                LexiaMainApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun LexiaMainApp(viewModel: LexiaViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
    val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()
    val isVaultUnlocked by viewModel.isVaultUnlocked.collectAsStateWithLifecycle()
    val snackBarMessage by viewModel.snackBarMessage.collectAsStateWithLifecycle()
    val showSecurityDialog by viewModel.showSecurityDialog.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackBarMessage) {
        snackBarMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearFeedback()
        }
    }

    // BackHandler: return to Chat if on sub-screens
    BackHandler(enabled = currentScreen != ScreenDestination.CHAT) {
        viewModel.navigateTo(ScreenDestination.CHAT)
    }

    Scaffold(
        topBar = {
            LexiaTopBar(
                currentScreen = currentScreen,
                userProfile = userProfile,
                isDarkTheme = isDarkTheme,
                isVaultUnlocked = isVaultUnlocked,
                onToggleProfile = { viewModel.toggleUserProfile() },
                onToggleDarkTheme = { viewModel.toggleDarkTheme() },
                onOpenSecurity = { viewModel.openSecurityDialog() }
            )
        },
        bottomBar = {
            LexiaBottomNavigationBar(
                currentScreen = currentScreen,
                onNavigate = { viewModel.navigateTo(it) },
                modifier = Modifier.navigationBarsPadding()
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {
                ScreenDestination.CHAT -> {
                    val messages by viewModel.chatMessages.collectAsStateWithLifecycle()
                    val isGenerating by viewModel.isChatGenerating.collectAsStateWithLifecycle()
                    val inputText by viewModel.chatInputText.collectAsStateWithLifecycle()
                    val chatError by viewModel.chatError.collectAsStateWithLifecycle()

                    ChatScreen(
                        messages = messages,
                        isGenerating = isGenerating,
                        inputText = inputText,
                        userProfile = userProfile,
                        onInputChanged = { viewModel.onChatInputChanged(it) },
                        onSendMessage = { viewModel.sendChatMessage(it) },
                        chatError = chatError,
                        onRetryMessage = { viewModel.retryLastChatMessage() },
                        onDismissError = { viewModel.dismissChatError() }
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
                    val cases by viewModel.cases.collectAsStateWithLifecycle()
                    val searchQuery by viewModel.caseSearchQuery.collectAsStateWithLifecycle()
                    val statusFilter by viewModel.caseStatusFilter.collectAsStateWithLifecycle()
                    val selectedCase by viewModel.selectedCaseDetail.collectAsStateWithLifecycle()
                    val showNewCaseDialog by viewModel.showNewCaseDialog.collectAsStateWithLifecycle()

                    CasesScreen(
                        cases = cases,
                        searchQuery = searchQuery,
                        statusFilter = statusFilter,
                        selectedCase = selectedCase,
                        showNewCaseDialog = showNewCaseDialog,
                        onSearchChanged = { viewModel.onCaseSearchQueryChanged(it) },
                        onStatusFilterSelected = { viewModel.onCaseStatusFilterSelected(it) },
                        onSelectCase = { viewModel.selectCaseDetail(it) },
                        onOpenNewCaseDialog = { viewModel.openNewCaseDialog() },
                        onCloseNewCaseDialog = { viewModel.closeNewCaseDialog() },
                        onCreateCase = { caseNumber, title, court, secretary, judge, client, counterparty, field, status, notes ->
                            viewModel.createNewCase(
                                caseNumber = caseNumber,
                                title = title,
                                court = court,
                                secretary = secretary,
                                judge = judge,
                                client = client,
                                counterparty = counterparty,
                                field = field,
                                status = status,
                                notes = notes
                            )
                        },
                        onDeleteCase = { viewModel.deleteCase(it) }
                    )
                }

                ScreenDestination.CALENDAR -> {
                    val deadlines by viewModel.deadlines.collectAsStateWithLifecycle()
                    val showNewDeadlineDialog by viewModel.showNewDeadlineDialog.collectAsStateWithLifecycle()

                    CalendarScreen(
                        deadlines = deadlines,
                        showNewDeadlineDialog = showNewDeadlineDialog,
                        onOpenNewDeadlineDialog = { viewModel.openNewDeadlineDialog() },
                        onCloseNewDeadlineDialog = { viewModel.closeNewDeadlineDialog() },
                        onCreateDeadline = { caseTitle, title, description, businessDays, isFatal ->
                            viewModel.createNewDeadline(
                                caseTitle = caseTitle,
                                title = title,
                                description = description,
                                businessDays = businessDays,
                                isFatal = isFatal
                            )
                        },
                        onToggleDeadline = { viewModel.toggleDeadline(it) },
                        onDeleteDeadline = { viewModel.deleteDeadline(it) }
                    )
                }

                ScreenDestination.ANALYTICS -> {
                    val cases by viewModel.cases.collectAsStateWithLifecycle()
                    val deadlines by viewModel.deadlines.collectAsStateWithLifecycle()
                    val auditLogs by viewModel.securityAuditLog.collectAsStateWithLifecycle()

                    AnalyticsScreen(
                        cases = cases,
                        deadlines = deadlines,
                        auditLogs = auditLogs,
                        onExportExcel = { context -> viewModel.exportExcel(context) },
                        onExportPdf = { context -> viewModel.exportPrintablePdf(context) }
                    )
                }
            }
        }
    }

    if (showSecurityDialog) {
        SecurityDialog(
            isVaultUnlocked = isVaultUnlocked,
            onDismiss = { viewModel.closeSecurityDialog() },
            onUnlockWithPin = { pin -> viewModel.verifyPinAndUnlockVault(pin) },
            onLockVault = { viewModel.lockVault() }
        )
    }
}
