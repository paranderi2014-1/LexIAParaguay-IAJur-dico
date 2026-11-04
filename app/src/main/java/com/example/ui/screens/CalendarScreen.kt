package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.DeadlineEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CalendarScreen(
    deadlines: List<DeadlineEntity>,
    showNewDeadlineDialog: Boolean,
    onOpenNewDeadlineDialog: () -> Unit,
    onCloseNewDeadlineDialog: () -> Unit,
    onCreateDeadline: (
        caseTitle: String,
        title: String,
        description: String,
        businessDays: Int,
        isFatal: Boolean
    ) -> Unit,
    onToggleDeadline: (DeadlineEntity) -> Unit,
    onDeleteDeadline: (DeadlineEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val pendingDeadlines = deadlines.filter { !it.isCompleted }
    val completedDeadlines = deadlines.filter { it.isCompleted }
    val urgentDeadlines = pendingDeadlines.filter { it.businessDaysRemaining <= 3 }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onOpenNewDeadlineDialog,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.testTag("add_deadline_fab")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agendar Plazo")
            }
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Header Banner: Art. 145 CPC Cómputo en días hábiles
            Surface(
                tonalElevation = 2.dp,
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.CalendarToday,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Agenda de Plazos Procesales",
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Text(
                        text = "Cómputo en Días Hábiles Judiciales conforme al Art. 145 del C.P.C. Paraguayo (excluye sábados, domingos, feriados y asuetos de la CSJ).",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                        lineHeight = 16.sp
                    )
                }
            }

            // Critical warning banner if there are urgent deadlines
            if (urgentDeadlines.isNotEmpty()) {
                Surface(
                    color = Color(0xFFEF4444).copy(alpha = 0.12f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = Color(0xFFEF4444),
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "¡Alerta de Términos Críticos!",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = Color(0xFFEF4444)
                            )
                            Text(
                                text = "Tiene ${urgentDeadlines.size} plazo(s) fatales que vencen en 3 días hábiles o menos.",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // Deadlines list
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Text(
                        text = "Plazos Activos (${pendingDeadlines.size})",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                items(pendingDeadlines, key = { it.id }) { deadline ->
                    DeadlineCard(
                        deadline = deadline,
                        onToggle = { onToggleDeadline(deadline) },
                        onDelete = { onDeleteDeadline(deadline) }
                    )
                }

                if (completedDeadlines.isNotEmpty()) {
                    item {
                        Text(
                            text = "Plazos Cumplidos (${completedDeadlines.size})",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 16.dp)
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

                item { Spacer(modifier = Modifier.height(72.dp)) }
            }
        }
    }

    if (showNewDeadlineDialog) {
        NewDeadlineDialog(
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

    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (deadline.isCompleted)
                MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
            else if (isUrgent)
                Color(0xFFFEF2F2)
            else
                MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = if (deadline.isCompleted) 0.dp else 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onToggle) {
                Icon(
                    imageVector = if (deadline.isCompleted)
                        Icons.Default.CheckCircle
                    else
                        Icons.Default.RadioButtonUnchecked,
                    contentDescription = "Marcar Cumplido",
                    tint = if (deadline.isCompleted)
                        Color(0xFF10B981)
                    else if (isUrgent)
                        Color(0xFFEF4444)
                    else
                        MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = deadline.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = if (deadline.isCompleted)
                            MaterialTheme.colorScheme.onSurfaceVariant
                        else
                            MaterialTheme.colorScheme.onSurface
                    )

                    if (!deadline.isCompleted) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = if (isUrgent) Color(0xFFEF4444) else MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = "${deadline.businessDaysRemaining} días hábiles",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isUrgent) Color.White else MaterialTheme.colorScheme.onPrimaryContainer,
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
                        modifier = Modifier.padding(top = 2.dp)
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
                        text = "Vence: $dateStr • ${if (deadline.isFatal) "Plazo Perentorio (Fatal)" else "Plazo Ordinario"}",
                        fontSize = 10.sp,
                        color = if (isUrgent) Color(0xFFEF4444) else MaterialTheme.colorScheme.onSurfaceVariant,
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
    onDismiss: () -> Unit,
    onConfirm: (
        caseTitle: String,
        title: String,
        description: String,
        businessDays: Int,
        isFatal: Boolean
    ) -> Unit
) {
    var caseTitle by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var businessDaysText by remember { mutableStateOf("5") }
    var isFatal by remember { mutableStateOf(true) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Agendar Plazo Judicial (C.P.C.)", fontWeight = FontWeight.Bold, fontSize = 17.sp) },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Actuación / Plazo *") },
                    placeholder = { Text("ej: Contestar traslado de demanda") },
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

                OutlinedTextField(
                    value = businessDaysText,
                    onValueChange = { businessDaysText = it },
                    label = { Text("Días Hábiles Judiciales *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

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
                        Text("Caduca de pleno derecho (Art. 145 CPC)", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = isFatal, onCheckedChange = { isFatal = it })
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val days = businessDaysText.toIntOrNull() ?: 5
                    if (title.isNotBlank()) {
                        onConfirm(caseTitle, title, description, days, isFatal)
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
