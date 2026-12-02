package com.example.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.AlertEntity
import com.example.data.local.CaseEntity
import com.example.data.local.DeadlineEntity
import com.example.data.model.JudicialEventType
import com.example.data.security.NotificationHelper
import com.example.ui.components.LexiaCard
import com.example.ui.components.LexiaGhostButton
import com.example.ui.components.LexiaGoldButton
import com.example.ui.components.LexiaHeroBanner
import com.example.ui.components.lexiaFilterChipColors
import com.example.ui.components.lexiaHeroHeight
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.StatusResolved
import com.example.ui.theme.StatusUrgent
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CalendarScreen(
    deadlines: List<DeadlineEntity>,
    cases: List<CaseEntity>,
    alerts: List<AlertEntity>,
    showNewDeadlineDialog: Boolean,
    onOpenNewDeadlineDialog: () -> Unit,
    onCloseNewDeadlineDialog: () -> Unit,
    onCreateDeadline: (
        caseId: String,
        caseTitle: String,
        title: String,
        description: String,
        eventType: JudicialEventType,
        businessDays: Int,
        isFatal: Boolean,
        reminderDaysBefore: Int,
        reminderHour: Int
    ) -> Unit,
    onDispatchPendingAlerts: () -> Unit,
    onToggleDeadline: (DeadlineEntity) -> Unit,
    onDeleteDeadline: (DeadlineEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var hasNotifPermission by remember { mutableStateOf(NotificationHelper.hasNotificationPermission(context)) }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasNotifPermission = granted
        if (granted) {
            onDispatchPendingAlerts()
        }
    }

    val pendingDeadlines = deadlines.filter { !it.isCompleted }
    val completedDeadlines = deadlines.filter { it.isCompleted }
    val urgentDeadlines = pendingDeadlines.filter { it.businessDaysRemaining <= 3 }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val wide = maxWidth >= 840.dp
        val heroHeight = lexiaHeroHeight(maxHeight, wide)

        Column(modifier = Modifier.fillMaxSize()) {
            LexiaHeroBanner(
                imageRes = R.drawable.photo_sala_juntas,
                title = "Agenda de Plazos y Audiencias",
                eyebrow = "Plazos Procesales",
                height = heroHeight,
                actions = {
                    LexiaGoldButton(
                        text = "Agendar Plazo",
                        icon = Icons.Default.Add,
                        onClick = onOpenNewDeadlineDialog,
                        modifier = Modifier.testTag("add_deadline_fab")
                    )
                    LexiaGhostButton(
                        text = if (hasNotifPermission) "Alertar (${alerts.size})" else "Activar Avisos",
                        icon = Icons.Default.NotificationsActive,
                        onClick = {
                            if (!hasNotifPermission && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                            } else {
                                onDispatchPendingAlerts()
                            }
                        },
                        modifier = Modifier.testTag("dispatch_alerts_button")
                    )
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = GoldDeep,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Registro manual vinculado al expediente (Art. 145 C.P.C.). Nota: El cómputo final de plazos procesales y feriados judiciales requiere validación profesional.",
                        fontSize = 11.sp,
                        lineHeight = 15.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (urgentDeadlines.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = StatusUrgent,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "¡Alerta de Términos Críticos!",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.5.sp,
                                color = StatusUrgent
                            )
                            Text(
                                text = "Tiene ${urgentDeadlines.size} evento(s) con vencimiento en 3 días hábiles o menos.",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                item {
                    Text(
                        text = "Eventos y Plazos Activos (${pendingDeadlines.size})",
                        style = MaterialTheme.typography.headlineSmall,
                        fontSize = 17.sp,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(top = 2.dp, bottom = 2.dp)
                    )
                }

                if (pendingDeadlines.isEmpty()) {
                    item {
                        LexiaCard(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = "No hay audiencias ni plazos agendados. Pulse '+' para registrar un evento vinculado a su expediente.",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    items(pendingDeadlines, key = { it.id }) { deadline ->
                        DeadlineCard(
                            deadline = deadline,
                            onToggle = { onToggleDeadline(deadline) },
                            onDelete = { onDeleteDeadline(deadline) }
                        )
                    }
                }

                if (completedDeadlines.isNotEmpty()) {
                    item {
                        Text(
                            text = "Plazos Cumplidos (${completedDeadlines.size})",
                            style = MaterialTheme.typography.headlineSmall,
                            fontSize = 17.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 10.dp)
                        )
                    }

                    items(completedDeadlines, key = { it.id }) { deadline ->
                        DeadlineCard(
                            deadline = deadline,
                            onToggle = { onToggleDeadline(deadline) },
                            onDelete = { onDeleteDeadline(deadline) }
                        )
                    }
                }

                item { Spacer(modifier = Modifier.height(6.dp)) }
            }
        }
    }

    if (showNewDeadlineDialog) {
        NewDeadlineDialog(
            cases = cases,
            onDismiss = onCloseNewDeadlineDialog,
            onConfirm = onCreateDeadline
        )
    }
}

@Composable
fun DeadlineCard(
    deadline: DeadlineEntity,
    onToggle: () -> Unit,
    onDelete: () -> Unit
) {
    val isUrgent = !deadline.isCompleted && deadline.businessDaysRemaining <= 3
    val dateStr = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(deadline.dueDateMillis))
    val typeEnum = runCatching { JudicialEventType.valueOf(deadline.eventType) }.getOrDefault(JudicialEventType.PLAZO_PROCESAL)

    Surface(
        color = when {
            deadline.isCompleted -> MaterialTheme.colorScheme.surface.copy(alpha = 0.62f)
            isUrgent -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.35f)
            else -> MaterialTheme.colorScheme.surface
        },
        shape = RoundedCornerShape(14.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onToggle) {
                Icon(
                    imageVector = if (deadline.isCompleted)
                        Icons.Default.CheckCircle
                    else
                        Icons.Default.RadioButtonUnchecked,
                    contentDescription = "Marcar Cumplido",
                    tint = when {
                        deadline.isCompleted -> StatusResolved
                        isUrgent -> StatusUrgent
                        else -> GoldDeep
                    }
                )
            }

            Spacer(modifier = Modifier.width(4.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${typeEnum.label}: ${deadline.title}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = if (deadline.isCompleted)
                            MaterialTheme.colorScheme.onSurfaceVariant
                        else
                            MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )

                    if (!deadline.isCompleted) {
                        Surface(
                            shape = RoundedCornerShape(5.dp),
                            color = if (isUrgent) StatusUrgent else GoldDeep.copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = "${deadline.businessDaysRemaining} d. háb.",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isUrgent) Color.White else GoldDeep,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Text(
                    text = "Causa: ${deadline.caseTitle}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )

                if (deadline.description.isNotBlank()) {
                    Text(
                        text = deadline.description,
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 2.dp),
                        maxLines = 2
                    )
                }

                Row(
                    modifier = Modifier.padding(top = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Alarm,
                        contentDescription = null,
                        modifier = Modifier.size(12.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Vence: $dateStr (${deadline.reminderHour}:00h) • Aviso ${deadline.reminderDaysBefore}d antes" +
                            if (deadline.alertSent) " • Notificado" else "",
                        fontSize = 10.sp,
                        color = if (isUrgent) StatusUrgent else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = if (isUrgent) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }

            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun NewDeadlineDialog(
    cases: List<CaseEntity>,
    onDismiss: () -> Unit,
    onConfirm: (
        caseId: String,
        caseTitle: String,
        title: String,
        description: String,
        eventType: JudicialEventType,
        businessDays: Int,
        isFatal: Boolean,
        reminderDaysBefore: Int,
        reminderHour: Int
    ) -> Unit
) {
    var selectedCaseId by remember { mutableStateOf(cases.firstOrNull()?.id ?: "") }
    var caseTitle by remember { mutableStateOf(cases.firstOrNull()?.title ?: "") }
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf(JudicialEventType.AUDIENCIA) }
    var businessDaysText by remember { mutableStateOf("5") }
    var reminderDays by remember { mutableIntStateOf(2) }
    var reminderHourText by remember { mutableStateOf("9") }
    var isFatal by remember { mutableStateOf(true) }

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(18.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Text(
                "Agendar Actuación / Plazo Judicial",
                fontFamily = MaterialTheme.typography.headlineSmall.fontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Tipo de Evento:", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    JudicialEventType.entries.forEach { t ->
                        FilterChip(
                            selected = selectedType == t,
                            onClick = { selectedType = t },
                            label = { Text(t.label, fontSize = 10.sp) },
                            colors = lexiaFilterChipColors()
                        )
                    }
                }

                if (cases.isNotEmpty()) {
                    Text("Vincular Expediente:", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        cases.forEach { c ->
                            FilterChip(
                                selected = selectedCaseId == c.id,
                                onClick = {
                                    selectedCaseId = c.id
                                    caseTitle = "${c.caseNumber} - ${c.title}"
                                },
                                label = { Text(c.caseNumber, fontSize = 10.sp) },
                                colors = lexiaFilterChipColors()
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Actuación / Audiencia *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = caseTitle,
                    onValueChange = { caseTitle = it },
                    label = { Text("Carátula o N° de Causa") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = businessDaysText,
                        onValueChange = { businessDaysText = it.filter { c -> c.isDigit() } },
                        label = { Text("Días Hábiles *") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = reminderHourText,
                        onValueChange = { reminderHourText = it.filter { c -> c.isDigit() } },
                        label = { Text("Hora (0-23)") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }

                Text("Anticipación de Alerta:", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(0, 1, 2, 3, 5).forEach { daysBefore ->
                        FilterChip(
                            selected = reminderDays == daysBefore,
                            onClick = { reminderDays = daysBefore },
                            label = { Text("${daysBefore}d antes", fontSize = 10.sp) },
                            colors = lexiaFilterChipColors()
                        )
                    }
                }

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Fundamento o Instrucciones") },
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Plazo Fatal / Perentorio", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Text(
                            "Requiere validación profesional (Art. 145 CPC)",
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(checked = isFatal, onCheckedChange = { isFatal = it })
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val days = businessDaysText.toIntOrNull() ?: 5
                    val hour = reminderHourText.toIntOrNull()?.coerceIn(0, 23) ?: 9
                    if (title.isNotBlank()) {
                        onConfirm(
                            selectedCaseId.ifBlank { "general" },
                            caseTitle,
                            title,
                            description,
                            selectedType,
                            days,
                            isFatal,
                            reminderDays,
                            hour
                        )
                    }
                },
                enabled = title.isNotBlank()
            ) {
                Text("Agendar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
