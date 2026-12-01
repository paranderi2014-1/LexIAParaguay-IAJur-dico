package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FactCheck
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.PostAdd
import androidx.compose.material.icons.filled.StopCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.domain.CitationVerificationDialogState
import com.example.data.domain.CitationVerificationStatus
import com.example.data.domain.VerifiedCitationItem
import com.example.data.local.CaseEntity
import com.example.data.local.ConversationEntity
import com.example.data.local.MessageEntity
import com.example.data.model.ChatMessage
import com.example.data.model.TtsPlaybackState
import com.example.ui.theme.Gold
import com.example.ui.theme.GoldLight
import com.example.ui.theme.Navy900
import com.example.ui.theme.WarmWhite
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChatMessageItem(
    message: ChatMessage,
    ttsState: TtsPlaybackState,
    onCopy: () -> Unit,
    onToggleTts: () -> Unit,
    onVerifyCitations: () -> Unit,
    onSaveAsDraft: () -> Unit,
    onCreateDeadline: () -> Unit,
    onSelectSuggestion: (String) -> Unit
) {
    val isUser = message.isFromUser
    val timeLabel = remember(message.timestamp) {
        SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(message.timestamp))
    }
    var showThinking by remember(message.id) { mutableStateOf(false) }

    val isTtsLoading = ttsState.activeMessageId == message.id && ttsState.isLoading
    val isTtsPlaying = ttsState.activeMessageId == message.id && ttsState.isPlaying

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("chat_message_${message.id}"),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        if (!isUser) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(if (message.isError) Color(0xFFEF4444) else Navy900),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Gavel,
                    contentDescription = "LexiaPy Asistente",
                    tint = GoldLight,
                    modifier = Modifier.size(16.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Column(
            modifier = Modifier.widthIn(min = 120.dp, max = 560.dp),
            horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
        ) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = when {
                        message.isError -> Color(0xFFEF4444).copy(alpha = 0.12f)
                        isUser -> Navy900
                        else -> MaterialTheme.colorScheme.surface
                    }
                ),
                border = when {
                    message.isError -> null
                    isUser -> BorderStroke(1.dp, Gold.copy(alpha = 0.28f))
                    else -> BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                },
                shape = RoundedCornerShape(
                    topStart = 18.dp,
                    topEnd = 18.dp,
                    bottomStart = if (isUser) 18.dp else 4.dp,
                    bottomEnd = if (isUser) 4.dp else 18.dp
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = if (isUser) 2.dp else 1.dp)
            ) {
                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                    // Header with role/fuero + HH:mm timestamp
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val headerText = buildString {
                            append(if (isUser) "VOS" else "LEXIAPY")
                            if (message.fuero.isNotBlank() && message.fuero != "General") {
                                append(" · ${message.fuero.uppercase()}")
                            }
                            if (!isUser && message.analysisMode.isNotBlank()) {
                                append(" · ${message.analysisMode.uppercase()}")
                            }
                        }
                        Text(
                            text = headerText,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.8.sp,
                            color = if (isUser) {
                                WarmWhite.copy(alpha = 0.78f)
                            } else {
                                MaterialTheme.colorScheme.primary
                            }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = timeLabel,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isUser) {
                                WarmWhite.copy(alpha = 0.78f)
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier.testTag("chat_time_${message.id}")
                        )
                    }

                    if (!message.attachmentName.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isUser) {
                                WarmWhite.copy(alpha = 0.16f)
                            } else {
                                MaterialTheme.colorScheme.primaryContainer
                            }
                        ) {
                            Text(
                                text = "Adjunto: ${message.attachmentName}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isUser) WarmWhite else MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    if (message.isDraftTemplate) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(bottom = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Description,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Borrador de Escrito Procesal",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    if (message.structuredAnswer != null) {
                        val sa = message.structuredAnswer
                        Text(
                            text = sa.titulo,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = sa.resumenEjecutivo,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 20.sp
                        )
                        if (sa.normativaAplicable.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Normativa aplicable:",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            sa.normativaAplicable.forEach { norm ->
                                Text(
                                    text = "• $norm",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        if (sa.analisisJuridico.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = sa.analisisJuridico,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurface,
                                lineHeight = 19.sp
                            )
                        }
                        if (sa.advertenciaAcademica.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = sa.advertenciaAcademica,
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        Text(
                            text = message.text,
                            fontSize = if (message.isDraftTemplate) 12.sp else 14.sp,
                            fontFamily = if (message.isDraftTemplate) FontFamily.Monospace else FontFamily.Default,
                            color = when {
                                message.isError -> MaterialTheme.colorScheme.error
                                isUser -> WarmWhite
                                else -> MaterialTheme.colorScheme.onSurface
                            },
                            lineHeight = if (message.isDraftTemplate) 18.sp else 20.sp
                        )
                    }

                    if (!isUser && !message.thinkingSummary.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        TextButton(
                            onClick = { showThinking = !showThinking },
                            modifier = Modifier.height(30.dp)
                        ) {
                            Text(
                                text = if (showThinking) "Ocultar razonamiento" else "Ver razonamiento jurídico",
                                fontSize = 11.sp
                            )
                        }
                        AnimatedVisibility(visible = showThinking) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = message.thinkingSummary,
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }

                    if (message.citations.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Fuentes Recuperadas (RAG / Web):",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            message.citations.forEach { citation ->
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                    border = CardDefaults.outlinedCardBorder()
                                ) {
                                    Text(
                                        text = "§ $citation",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }

                    if (!isUser && !message.isError && message.id != "welcome-01") {
                        Spacer(modifier = Modifier.height(6.dp))
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.18f))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = onToggleTts,
                                modifier = Modifier
                                    .size(40.dp)
                                    .testTag("chat_tts_button_${message.id}")
                            ) {
                                if (isTtsLoading) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(16.dp),
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Icon(
                                        imageVector = if (isTtsPlaying) Icons.Default.StopCircle else Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = if (isTtsPlaying) "Detener voz" else "Escuchar respuesta con Gemini TTS",
                                        tint = if (isTtsPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            IconButton(
                                onClick = onVerifyCitations,
                                modifier = Modifier
                                    .size(40.dp)
                                    .testTag("chat_verify_button_${message.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.FactCheck,
                                    contentDescription = "Verificar citas legales",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            IconButton(
                                onClick = onSaveAsDraft,
                                modifier = Modifier
                                    .size(40.dp)
                                    .testTag("chat_save_draft_button_${message.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PostAdd,
                                    contentDescription = "Guardar como borrador en Documentos",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            IconButton(
                                onClick = onCreateDeadline,
                                modifier = Modifier
                                    .size(40.dp)
                                    .testTag("chat_create_task_button_${message.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.EventAvailable,
                                    contentDescription = "Crear plazo procesal desde consulta",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            IconButton(
                                onClick = onCopy,
                                modifier = Modifier
                                    .size(40.dp)
                                    .testTag("chat_copy_button_${message.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ContentCopy,
                                    contentDescription = "Copiar respuesta",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    } else if (!isUser && !message.isError) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            IconButton(
                                onClick = onCopy,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ContentCopy,
                                    contentDescription = "Copiar",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (message.suggestedFollowUps.isNotEmpty()) {
                Column(
                    modifier = Modifier.padding(top = 6.dp, start = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    message.suggestedFollowUps.forEach { suggestion ->
                        Surface(
                            onClick = { onSelectSuggestion(suggestion) },
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                            modifier = Modifier.padding(end = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(12.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = suggestion,
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CitationVerificationDialog(
    state: CitationVerificationDialogState,
    onDismiss: () -> Unit,
    onReportIssue: (VerifiedCitationItem, String) -> Unit
) {
    val context = LocalContext.current
    var reportingItem by remember { mutableStateOf<VerifiedCitationItem?>(null) }
    var reportReason by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text("Verificación de Citas Normativas", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(
                    text = "Motor: ${state.modelUsed}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                state.items.forEach { item ->
                    val badgeColor = when (item.status) {
                        CitationVerificationStatus.VERIFICADA_CORPUS -> Color(0xFF10B981)
                        CitationVerificationStatus.RESPALDO_WEB_OFICIAL -> Color(0xFF3B82F6)
                        CitationVerificationStatus.NORMA_CON_REFORMA -> Color(0xFFF59E0B)
                        CitationVerificationStatus.REQUIERE_VERIFICACION -> Color(0xFFEF4444)
                    }
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                        )
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = badgeColor.copy(alpha = 0.16f)
                            ) {
                                Text(
                                    text = item.status.label,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = badgeColor,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(item.detectedReference, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text(
                                text = "${item.matchedDocumentTitle} · ${item.matchedArticle}",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = item.excerpt,
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                            Text(
                                text = item.diagnosticNote,
                                fontSize = 10.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                TextButton(
                                    onClick = {
                                        runCatching {
                                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.officialUrl)))
                                        }
                                    }
                                ) {
                                    Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Abrir fuente", fontSize = 11.sp)
                                }
                                TextButton(
                                    onClick = {
                                        reportingItem = item
                                        reportReason = ""
                                    }
                                ) {
                                    Icon(Icons.Default.Flag, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Reportar", fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) { Text("Cerrar") }
        }
    )

    reportingItem?.let { item ->
        AlertDialog(
            onDismissRequest = { reportingItem = null },
            title = { Text("Reportar Cita para Auditoría", fontWeight = FontWeight.Bold, fontSize = 15.sp) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(item.detectedReference, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    OutlinedTextField(
                        value = reportReason,
                        onValueChange = { reportReason = it },
                        label = { Text("Motivo o corrección sugerida") },
                        placeholder = { Text("Ej: Artículo derogado o modificado por ley posterior") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onReportIssue(item, reportReason.ifBlank { "Revisión manual solicitada" })
                        reportingItem = null
                    }
                ) { Text("Enviar reporte") }
            },
            dismissButton = {
                TextButton(onClick = { reportingItem = null }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
fun CreateDeadlineFromChatDialog(
    initialTitle: String,
    onDismiss: () -> Unit,
    onCreate: (title: String, days: Int, isFatal: Boolean) -> Unit
) {
    var title by remember(initialTitle) { mutableStateOf(initialTitle.take(80)) }
    var daysText by remember { mutableStateOf("5") }
    var isFatal by remember { mutableStateOf(true) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Crear Plazo Procesal", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Descripción del plazo") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = daysText,
                    onValueChange = { daysText = it.filter(Char::isDigit).take(3) },
                    label = { Text("Días hábiles") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isFatal, onCheckedChange = { isFatal = it })
                    Text("Plazo perentorio / fatal", fontSize = 13.sp)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val days = daysText.toIntOrNull()?.coerceIn(1, 365) ?: 5
                    onCreate(title.ifBlank { "Plazo procesal desde Asistente IA" }, days, isFatal)
                }
            ) { Text("Agendar plazo") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}

@Composable
fun ChatCaseAndHistoryDialogs(
    cases: List<CaseEntity>,
    linkedCaseId: String?,
    savedConversations: List<ConversationEntity>,
    showLinkCaseDialog: Boolean,
    showSaveDialog: Boolean,
    showHistoryDialog: Boolean,
    viewingConversation: ConversationEntity?,
    observeMessages: (String) -> Flow<List<MessageEntity>>,
    onDismissLinkCase: () -> Unit,
    onSelectLinkedCase: (String?) -> Unit,
    onDismissSave: () -> Unit,
    onSaveConsultation: (caseId: String, title: String) -> Unit,
    onDismissHistory: () -> Unit,
    onSelectConversation: (ConversationEntity?) -> Unit
) {
    if (showLinkCaseDialog) {
        AlertDialog(
            onDismissRequest = onDismissLinkCase,
            title = { Text("Vincular Expediente al Chat", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "El motor RAG y la IA contextualizan la respuesta con los datos del expediente seleccionado.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedButton(
                        onClick = {
                            onSelectLinkedCase(null)
                            onDismissLinkCase()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Sin expediente vinculado")
                    }
                    if (cases.isEmpty()) {
                        Text("No hay expedientes registrados aún.", fontSize = 12.sp)
                    } else {
                        cases.forEach { c ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onSelectLinkedCase(c.id)
                                        onDismissLinkCase()
                                    },
                                colors = CardDefaults.cardColors(
                                    containerColor = if (c.id == linkedCaseId) {
                                        MaterialTheme.colorScheme.primaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                                    }
                                )
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(c.caseNumber, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    Text(c.title, fontSize = 12.sp, maxLines = 2)
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = onDismissLinkCase) { Text("Cerrar") } }
        )
    }

    if (showSaveDialog) {
        var title by remember { mutableStateOf("") }
        var targetCaseId by remember { mutableStateOf(linkedCaseId ?: cases.firstOrNull()?.id ?: "") }
        AlertDialog(
            onDismissRequest = onDismissSave,
            title = { Text("Guardar Consulta en Expediente", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Título de la consulta") },
                        placeholder = { Text("Ej: Análisis de prescripción Art. 659 CC") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text("Seleccione el expediente destino:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    if (cases.isEmpty()) {
                        Text(
                            "Cree primero un expediente en la pestaña Expedientes para asociar la consulta.",
                            fontSize = 12.sp,
                            color = Color(0xFFEF4444)
                        )
                    } else {
                        cases.forEach { c ->
                            FilterChip(
                                selected = targetCaseId == c.id,
                                onClick = { targetCaseId = c.id },
                                label = { Text("${c.caseNumber} - ${c.title}", maxLines = 1, fontSize = 11.sp) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onSaveConsultation(targetCaseId, title)
                        onDismissSave()
                    },
                    enabled = targetCaseId.isNotBlank()
                ) { Text("Guardar") }
            },
            dismissButton = { TextButton(onClick = onDismissSave) { Text("Cancelar") } }
        )
    }

    if (showHistoryDialog) {
        AlertDialog(
            onDismissRequest = onDismissHistory,
            title = { Text("Historial de Consultas Guardadas", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (savedConversations.isEmpty()) {
                        Text("Aún no ha guardado consultas en ningún expediente.", fontSize = 12.sp)
                    } else {
                        savedConversations.forEach { conv ->
                            val caseRef = cases.firstOrNull { it.id == conv.expedienteId }
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onSelectConversation(conv)
                                        onDismissHistory()
                                    },
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                )
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(conv.titulo, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                    Text(
                                        text = caseRef?.let { "${it.caseNumber} • ${it.title}" } ?: "Expediente: ${conv.expedienteId}",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = onDismissHistory) { Text("Cerrar") } }
        )
    }

    viewingConversation?.let { conv ->
        val savedMsgs by observeMessages(conv.id).collectAsStateWithLifecycle(initialValue = emptyList())
        AlertDialog(
            onDismissRequest = { onSelectConversation(null) },
            title = { Text(conv.titulo, fontWeight = FontWeight.Bold, fontSize = 16.sp) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    savedMsgs.forEach { m ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (m.rol == "user") {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = if (m.rol == "user") "Consulta:" else "LexiaPy IA:",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                                Text(text = m.contenido, fontSize = 12.sp)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = { onSelectConversation(null) }) { Text("Cerrar") }
            }
        )
    }
}
