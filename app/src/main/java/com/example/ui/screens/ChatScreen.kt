package com.example.ui.screens

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.speech.RecognizerIntent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AddComment
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.HistoryToggleOff
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.TimerOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.domain.CitationVerificationDialogState
import com.example.data.domain.VerifiedCitationItem
import com.example.data.local.CaseEntity
import com.example.data.local.ConversationEntity
import com.example.data.local.MessageEntity
import com.example.data.model.AnalysisOption
import com.example.data.model.ChatMessage
import com.example.data.model.LegalField
import com.example.data.model.PendingChatAttachment
import com.example.data.model.TtsPlaybackState
import com.example.data.model.UserProfile
import com.example.ui.theme.Gold
import com.example.ui.theme.GoldInk
import com.example.ui.theme.GoldLight
import com.example.ui.theme.LexiaSerif
import com.example.ui.theme.Navy800
import com.example.ui.theme.Navy900
import com.example.ui.theme.NavyLine
import com.example.ui.theme.WarmWhite
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

@Composable
fun ChatScreen(
    messages: List<ChatMessage>,
    isGenerating: Boolean,
    inputText: String,
    userProfile: UserProfile,
    cases: List<CaseEntity>,
    linkedCaseId: String?,
    savedConversations: List<ConversationEntity>,
    selectedAnalysisOption: AnalysisOption = AnalysisOption.WEB_SEARCH,
    selectedFuero: String = "General",
    isTemporaryChat: Boolean = false,
    isStructuredMode: Boolean = false,
    pendingAttachment: PendingChatAttachment? = null,
    ttsState: TtsPlaybackState = TtsPlaybackState(),
    citationVerificationState: CitationVerificationDialogState? = null,
    observeMessages: (String) -> Flow<List<MessageEntity>>,
    onSelectLinkedCase: (String?) -> Unit,
    onSaveConsultation: (caseId: String, title: String) -> Unit,
    onInputChanged: (String) -> Unit,
    onSendMessage: (String?) -> Unit,
    onSelectAnalysisOption: (AnalysisOption) -> Unit = {},
    onSelectFuero: (String) -> Unit = {},
    onToggleTemporaryChat: () -> Unit = {},
    onToggleStructuredMode: () -> Unit = {},
    onNewConversation: () -> Unit = {},
    onAttachDeviceImage: (Uri) -> Unit = {},
    onAttachStorageDocument: (Uri) -> Unit = {},
    onClearAttachment: () -> Unit = {},
    onToggleTts: (String, String) -> Unit = { _, _ -> },
    onVerifyCitations: (ChatMessage) -> Unit = {},
    onDismissCitationVerification: () -> Unit = {},
    onReportCitationIssue: (VerifiedCitationItem, String) -> Unit = { _, _ -> },
    onSaveMessageAsDraft: (ChatMessage) -> Unit = {},
    onCreateDeadlineFromChat: (title: String, days: Int, isFatal: Boolean) -> Unit = { _, _, _ -> },
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    var showLinkCaseDialog by remember { mutableStateOf(false) }
    var showSaveDialog by remember { mutableStateOf(false) }
    var showHistoryDialog by remember { mutableStateOf(false) }
    var viewingConversation by remember { mutableStateOf<ConversationEntity?>(null) }
    var deadlineDraftTitle by remember { mutableStateOf<String?>(null) }

    var attachMenuExpanded by remember { mutableStateOf(false) }
    var analyzeMenuExpanded by remember { mutableStateOf(false) }
    var moreMenuExpanded by remember { mutableStateOf(false) }
    var fueroSubmenuExpanded by remember { mutableStateOf(false) }

    var activeBubbleHint by remember { mutableStateOf<String?>(null) }

    fun showBubbleHint(text: String) {
        activeBubbleHint = text
    }

    LaunchedEffect(activeBubbleHint) {
        if (activeBubbleHint != null) {
            delay(2500L)
            activeBubbleHint = null
        }
    }

    val deviceImagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) onAttachDeviceImage(uri)
    }

    val storageDocumentPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) onAttachStorageDocument(uri)
    }

    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val spoken = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()
                ?.trim()
            if (!spoken.isNullOrBlank()) {
                val merged = if (inputText.isBlank()) spoken else "${inputText.trim()} $spoken"
                onInputChanged(merged)
            }
        }
    }

    val linkedCase = cases.firstOrNull { it.id == linkedCaseId }
    val fueroOptions = remember {
        listOf("General") + LegalField.entries.map { it.displayName }
    }

    // Auto-scroll smoothly whenever messages arrive or stream text grows
    val lastTextLen = messages.lastOrNull()?.text?.length ?: 0
    LaunchedEffect(messages.size, lastTextLen, isGenerating) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    val quickQuestions = if (userProfile == UserProfile.ABOGADO) {
        listOf(
            "Cómputo de plazo para contestar demanda ordinaria",
            "Indemnización Art. 91 Código del Trabajo",
            "Redactar escrito con excepción de prescripción",
            "Caducidad y perención de instancia Art. 172 CPC",
            "Criterio de la Sala Civil CSJ sobre daño moral"
        )
    } else {
        listOf(
            "¿Cuánto me corresponde si me despidieron sin justa causa?",
            "¿Cómo solicitar la cuota de alimentos para mi hijo?",
            "¿Qué plazos tengo para apelar una sentencia?",
            "¿Cómo calcular el aguinaldo proporcional?",
            "Guía de trámites judiciales para ciudadanos"
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(vertical = 12.dp)
                ) {
                    Text(
                        text = "LexiaPy · Consultas y Contexto",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    NavigationDrawerItem(
                        label = { Text("Nueva consulta") },
                        icon = { Icon(Icons.Default.AddComment, contentDescription = null) },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            onNewConversation()
                        }
                    )
                    NavigationDrawerItem(
                        label = {
                            Text(linkedCase?.let { "Expediente: ${it.caseNumber}" } ?: "Vincular Expediente")
                        },
                        icon = { Icon(Icons.Default.Folder, contentDescription = null) },
                        selected = linkedCase != null,
                        onClick = {
                            scope.launch { drawerState.close() }
                            showLinkCaseDialog = true
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Guardar consulta en expediente") },
                        icon = { Icon(Icons.Default.BookmarkAdd, contentDescription = null) },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            showSaveDialog = true
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Historial guardado (${savedConversations.size})") },
                        icon = { Icon(Icons.Default.History, contentDescription = null) },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            showHistoryDialog = true
                        }
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    Text(
                        text = "Consultas sugeridas (${userProfile.label})",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                    quickQuestions.forEach { q ->
                        NavigationDrawerItem(
                            label = { Text(q, fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis) },
                            icon = { Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp)) },
                            selected = false,
                            onClick = {
                                scope.launch { drawerState.close() }
                                onSendMessage(q)
                            }
                        )
                    }
                }
            }
        }
    ) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .imePadding()
        ) {
            // Encabezado institucional del asistente
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Brush.linearGradient(listOf(Navy800, Navy900)))
                    .border(1.dp, NavyLine, RoundedCornerShape(14.dp))
                    .padding(horizontal = 6.dp, vertical = 3.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        showBubbleHint("Menú de consultas, expediente vinculado e historial")
                        scope.launch { drawerState.open() }
                    },
                    modifier = Modifier
                        .size(44.dp)
                        .testTag("chat_drawer_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Menú de consultas",
                        tint = GoldLight
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Asistente IA",
                        fontFamily = LexiaSerif,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = WarmWhite,
                        maxLines = 1
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (isTemporaryChat) {
                            Surface(
                                shape = CircleShape,
                                color = Gold.copy(alpha = 0.16f)
                            ) {
                                Text(
                                    text = "Chat temporal",
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = GoldLight,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                )
                            }
                        } else if (linkedCase != null) {
                            Surface(
                                shape = CircleShape,
                                color = Gold.copy(alpha = 0.16f)
                            ) {
                                Text(
                                    text = linkedCase.caseNumber,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = GoldLight,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                )
                            }
                        } else if (selectedAnalysisOption != AnalysisOption.WEB_SEARCH || selectedFuero != "General" || isStructuredMode) {
                            val badge = buildString {
                                append(selectedAnalysisOption.label)
                                if (selectedFuero != "General") append(" · $selectedFuero")
                                if (isStructuredMode) append(" · Dictamen")
                            }
                            Surface(
                                shape = CircleShape,
                                color = Color.White.copy(alpha = 0.08f)
                            ) {
                                Text(
                                    text = badge,
                                    fontSize = 10.5.sp,
                                    color = WarmWhite.copy(alpha = 0.82f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }

                IconButton(
                    onClick = {
                        onToggleTemporaryChat()
                        showBubbleHint(
                            if (!isTemporaryChat) "Chat temporal activado (sin historial ni auditoría)"
                            else "Chat temporal desactivado"
                        )
                    },
                    modifier = Modifier
                        .size(44.dp)
                        .testTag("chat_temp_toggle_button")
                ) {
                    Icon(
                        imageVector = if (isTemporaryChat) Icons.Default.TimerOff else Icons.Default.HistoryToggleOff,
                        contentDescription = "Alternar chat temporal",
                        tint = if (isTemporaryChat) GoldLight else WarmWhite.copy(alpha = 0.7f)
                    )
                }
            }

            // Generating indicator
            AnimatedVisibility(visible = isGenerating) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 4.dp)
                ) {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "${selectedAnalysisOption.label} · Consultando RAG jurídico y Gemini...",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // Full-width / full-height conversation canvas
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .testTag("chat_messages_list"),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages, key = { it.id }) { message ->
                    ChatMessageItem(
                        message = message,
                        ttsState = ttsState,
                        onCopy = {
                            clipboardManager.setText(AnnotatedString(message.text))
                            Toast.makeText(context, "Texto copiado al portapapeles", Toast.LENGTH_SHORT).show()
                        },
                        onToggleTts = { onToggleTts(message.id, message.text) },
                        onVerifyCitations = { onVerifyCitations(message) },
                        onSaveAsDraft = { onSaveMessageAsDraft(message) },
                        onCreateDeadline = {
                            val titleHint = message.text.lineSequence().firstOrNull().orEmpty().take(60)
                            deadlineDraftTitle = titleHint.ifBlank { "Plazo procesal desde chat" }
                        },
                        onSelectSuggestion = { suggestion ->
                            onSendMessage(suggestion)
                        }
                    )
                }
            }

            // Floating explanation bubble when icon buttons are tapped
            AnimatedVisibility(
                visible = activeBubbleHint != null,
                enter = fadeIn(),
                exit = fadeOut(),
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.inverseSurface,
                    tonalElevation = 4.dp,
                    modifier = Modifier.testTag("chat_floating_hint")
                ) {
                    Text(
                        text = activeBubbleHint.orEmpty(),
                        color = MaterialTheme.colorScheme.inverseOnSurface,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }

            // Fixed bottom input dock
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (pendingAttachment != null) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Adjunto: ${pendingAttachment.name}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(
                                    onClick = onClearAttachment,
                                    modifier = Modifier.size(28.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Quitar adjunto",
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Centered vertically expandable text input + send button
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputText,
                            onValueChange = onInputChanged,
                            placeholder = {
                                Text(
                                    text = if (userProfile == UserProfile.ABOGADO) {
                                        "Consulta jurídica paraguaya (ej: Art. 396 CPC, prescripción)..."
                                    } else {
                                        "Escribe tu consulta legal en lenguaje sencillo..."
                                    },
                                    fontSize = 13.sp,
                                    maxLines = 2
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("chat_input_field"),
                            minLines = 1,
                            maxLines = 6,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                            keyboardActions = KeyboardActions(
                                onSend = {
                                    if (!isGenerating && (inputText.isNotBlank() || pendingAttachment != null)) {
                                        onSendMessage(null)
                                    }
                                }
                            ),
                            shape = RoundedCornerShape(20.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                            )
                        )

                        val canSend = !isGenerating && (inputText.isNotBlank() || pendingAttachment != null)
                        IconButton(
                            onClick = { onSendMessage(null) },
                            enabled = canSend,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(
                                    if (canSend) Gold else MaterialTheme.colorScheme.surfaceVariant
                                )
                                .testTag("chat_send_button")
                        ) {
                            if (isGenerating) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = GoldInk,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.Send,
                                    contentDescription = "Enviar consulta",
                                    tint = if (canSend) GoldInk else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    // Icon-only bottom toolbar: Left Attach, Center Analyze + More (...), Right Black Circular Mic
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Left: Attach icon-only button
                        Box {
                            IconButton(
                                onClick = {
                                    attachMenuExpanded = true
                                    showBubbleHint("Adjuntar imagen o documento para analizar")
                                },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("chat_attach_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AttachFile,
                                    contentDescription = "Adjuntar archivo",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            DropdownMenu(
                                expanded = attachMenuExpanded,
                                onDismissRequest = { attachMenuExpanded = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Desde el dispositivo") },
                                    leadingIcon = { Icon(Icons.Default.Smartphone, contentDescription = null) },
                                    onClick = {
                                        attachMenuExpanded = false
                                        deviceImagePicker.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Desde el almacenamiento") },
                                    leadingIcon = { Icon(Icons.Default.FolderOpen, contentDescription = null) },
                                    onClick = {
                                        attachMenuExpanded = false
                                        storageDocumentPicker.launch(
                                            arrayOf("application/pdf", "text/*", "application/json")
                                        )
                                    }
                                )
                            }
                        }

                        // Center: Analyze (6 modes) + More options (...) — both icon-only
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box {
                                IconButton(
                                    onClick = {
                                        analyzeMenuExpanded = true
                                        showBubbleHint("Modo Analizar (${selectedAnalysisOption.label})")
                                    },
                                    modifier = Modifier
                                        .size(48.dp)
                                        .testTag("chat_analyze_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AutoAwesome,
                                        contentDescription = "Modos de análisis jurídico",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                DropdownMenu(
                                    expanded = analyzeMenuExpanded,
                                    onDismissRequest = { analyzeMenuExpanded = false }
                                ) {
                                    AnalysisOption.entries.forEach { option ->
                                        DropdownMenuItem(
                                            text = {
                                                Column {
                                                    Text(option.label, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                                                    Text(
                                                        text = option.description,
                                                        fontSize = 11.sp,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            },
                                            trailingIcon = if (selectedAnalysisOption == option) {
                                                { Icon(Icons.Default.Check, contentDescription = null) }
                                            } else null,
                                            onClick = {
                                                analyzeMenuExpanded = false
                                                onSelectAnalysisOption(option)
                                                showBubbleHint("Modo: ${option.label}")
                                            }
                                        )
                                    }
                                }
                            }

                            Box {
                                IconButton(
                                    onClick = {
                                        fueroSubmenuExpanded = false
                                        moreMenuExpanded = true
                                        showBubbleHint("Fuero, dictamen estructurado, expediente y nueva consulta")
                                    },
                                    modifier = Modifier
                                        .size(48.dp)
                                        .testTag("chat_more_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.MoreHoriz,
                                        contentDescription = "Más opciones",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                DropdownMenu(
                                    expanded = moreMenuExpanded,
                                    onDismissRequest = {
                                        moreMenuExpanded = false
                                        fueroSubmenuExpanded = false
                                    }
                                ) {
                                    if (!fueroSubmenuExpanded) {
                                        DropdownMenuItem(
                                            text = { Text("Fuero: $selectedFuero") },
                                            leadingIcon = { Icon(Icons.Default.Gavel, contentDescription = null) },
                                            onClick = { fueroSubmenuExpanded = true }
                                        )
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    if (isStructuredMode) "Salir de Dictamen estructurado"
                                                    else "Dictamen estructurado"
                                                )
                                            },
                                            leadingIcon = { Icon(Icons.AutoMirrored.Filled.Article, contentDescription = null) },
                                            onClick = {
                                                moreMenuExpanded = false
                                                onToggleStructuredMode()
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = {
                                                Text(linkedCase?.let { "Expediente: ${it.caseNumber}" } ?: "Vincular expediente")
                                            },
                                            leadingIcon = { Icon(Icons.Default.Folder, contentDescription = null) },
                                            onClick = {
                                                moreMenuExpanded = false
                                                showLinkCaseDialog = true
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Guardar consulta en expediente") },
                                            leadingIcon = { Icon(Icons.Default.BookmarkAdd, contentDescription = null) },
                                            onClick = {
                                                moreMenuExpanded = false
                                                showSaveDialog = true
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Historial (${savedConversations.size})") },
                                            leadingIcon = { Icon(Icons.Default.History, contentDescription = null) },
                                            onClick = {
                                                moreMenuExpanded = false
                                                showHistoryDialog = true
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Nueva consulta") },
                                            leadingIcon = { Icon(Icons.Default.AddComment, contentDescription = null) },
                                            onClick = {
                                                moreMenuExpanded = false
                                                onNewConversation()
                                                showBubbleHint("Nueva consulta iniciada")
                                            }
                                        )
                                    } else {
                                        fueroOptions.forEach { fuero ->
                                            DropdownMenuItem(
                                                text = { Text(fuero) },
                                                trailingIcon = if (selectedFuero == fuero) {
                                                    { Icon(Icons.Default.Check, contentDescription = null) }
                                                } else null,
                                                onClick = {
                                                    fueroSubmenuExpanded = false
                                                    moreMenuExpanded = false
                                                    onSelectFuero(fuero)
                                                    showBubbleHint("Fuero: $fuero")
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Right: Black circular Microphone icon-only button
                        IconButton(
                            onClick = {
                                showBubbleHint("Dictado por voz en castellano (Paraguay)")
                                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                    putExtra(
                                        RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                                        RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                                    )
                                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es-PY")
                                    putExtra(
                                        RecognizerIntent.EXTRA_PROMPT,
                                        "Formula tu consulta jurídica paraguaya"
                                    )
                                }
                                try {
                                    speechLauncher.launch(intent)
                                } catch (_: ActivityNotFoundException) {
                                    showBubbleHint("Dictado por voz no disponible en este dispositivo")
                                }
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Navy900)
                                .testTag("chat_mic_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                contentDescription = "Dictado por voz",
                                tint = GoldLight,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    citationVerificationState?.let { verification ->
        CitationVerificationDialog(
            state = verification,
            onDismiss = onDismissCitationVerification,
            onReportIssue = onReportCitationIssue
        )
    }

    deadlineDraftTitle?.let { initial ->
        CreateDeadlineFromChatDialog(
            initialTitle = initial,
            onDismiss = { deadlineDraftTitle = null },
            onCreate = { title, days, isFatal ->
                onCreateDeadlineFromChat(title, days, isFatal)
                deadlineDraftTitle = null
            }
        )
    }

    ChatCaseAndHistoryDialogs(
        cases = cases,
        linkedCaseId = linkedCaseId,
        savedConversations = savedConversations,
        showLinkCaseDialog = showLinkCaseDialog,
        showSaveDialog = showSaveDialog,
        showHistoryDialog = showHistoryDialog,
        viewingConversation = viewingConversation,
        observeMessages = observeMessages,
        onDismissLinkCase = { showLinkCaseDialog = false },
        onSelectLinkedCase = onSelectLinkedCase,
        onDismissSave = { showSaveDialog = false },
        onSaveConsultation = onSaveConsultation,
        onDismissHistory = { showHistoryDialog = false },
        onSelectConversation = { viewingConversation = it }
    )
}
