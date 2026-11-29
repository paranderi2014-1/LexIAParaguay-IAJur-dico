package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.CaseEntity
import com.example.data.local.ClientEntity
import com.example.data.local.ContractAnalysisEntity
import com.example.data.local.ContractFindingEntity
import com.example.data.local.DocumentEntity
import com.example.data.local.TemplateEntity
import com.example.data.model.ClientType
import com.example.data.model.CrmStatus
import com.example.data.model.RiskLevel

@Composable
fun ClientsCrmDialog(
    clients: List<ClientEntity>,
    onDismiss: () -> Unit,
    onSaveClient: (
        id: String?,
        nombre: String,
        apellido: String,
        documento: String,
        telefono: String,
        email: String,
        direccion: String,
        tipoCliente: String,
        honorariosGs: Long,
        estadoCrm: String
    ) -> Unit,
    onDeleteClient: (ClientEntity) -> Unit
) {
    var editingClient by remember { mutableStateOf<ClientEntity?>(null) }
    var showForm by remember { mutableStateOf(false) }

    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var documento by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var honorariosText by remember { mutableStateOf("0") }
    var tipoCliente by remember { mutableStateOf(ClientType.PERSONA_FISICA) }
    var estadoCrm by remember { mutableStateOf(CrmStatus.ACTIVO) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Clientes & CRM Jurídico", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                TextButton(onClick = {
                    editingClient = null
                    nombre = ""; apellido = ""; documento = ""; telefono = ""
                    email = ""; direccion = ""; honorariosText = "0"
                    tipoCliente = ClientType.PERSONA_FISICA
                    estadoCrm = CrmStatus.ACTIVO
                    showForm = !showForm
                }) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Text(if (showForm) "Ver Lista" else "Nuevo")
                }
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (showForm) {
                    OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre / Razón Social *") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = apellido, onValueChange = { apellido = it }, label = { Text("Apellido / Tipo Societario *") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = documento, onValueChange = { documento = it }, label = { Text("C.I. o R.U.C. *") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Teléfono / WhatsApp") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Correo electrónico") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = direccion, onValueChange = { direccion = it }, label = { Text("Dirección") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = honorariosText, onValueChange = { honorariosText = it.filter { ch -> ch.isDigit() } }, label = { Text("Cotización / Honorarios (Gs.)") }, singleLine = true, modifier = Modifier.fillMaxWidth())

                    Text("Tipo de Cliente:", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        ClientType.entries.forEach { t ->
                            FilterChip(selected = tipoCliente == t, onClick = { tipoCliente = t }, label = { Text(t.label, fontSize = 11.sp) })
                        }
                    }

                    Text("Estado CRM:", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        CrmStatus.entries.forEach { st ->
                            FilterChip(selected = estadoCrm == st, onClick = { estadoCrm = st }, label = { Text(st.label, fontSize = 10.sp) })
                        }
                    }

                    Button(
                        onClick = {
                            onSaveClient(
                                editingClient?.id,
                                nombre,
                                apellido,
                                documento,
                                telefono,
                                email,
                                direccion,
                                tipoCliente.name,
                                honorariosText.toLongOrNull() ?: 0L,
                                estadoCrm.name
                            )
                            showForm = false
                        },
                        enabled = nombre.isNotBlank() && documento.isNotBlank(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (editingClient == null) "Guardar Cliente" else "Actualizar Cliente")
                    }
                } else if (clients.isEmpty()) {
                    Text("No hay clientes registrados. Pulse '+ Nuevo' para crear el primer cliente.", fontSize = 12.sp)
                } else {
                    clients.forEach { c ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    editingClient = c
                                    nombre = c.nombre
                                    apellido = c.apellido
                                    documento = c.documento
                                    telefono = c.telefono
                                    email = c.email
                                    direccion = c.direccion
                                    honorariosText = c.honorariosGs.toString()
                                    tipoCliente = runCatching { ClientType.valueOf(c.tipoCliente) }.getOrDefault(ClientType.PERSONA_FISICA)
                                    estadoCrm = runCatching { CrmStatus.valueOf(c.estadoCrm) }.getOrDefault(CrmStatus.ACTIVO)
                                    showForm = true
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("${c.nombre} ${c.apellido}".trim(), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                    Text("Doc: ${c.documento} • CRM: ${c.estadoCrm}", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
                                    if (c.honorariosGs > 0L) {
                                        Text("Honorarios: Gs. ${c.honorariosGs}", fontSize = 11.sp)
                                    }
                                }
                                IconButton(onClick = { onDeleteClient(c) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Eliminar cliente", tint = Color(0xFFEF4444), modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Cerrar") }
        }
    )
}

@Composable
fun TemplateGeneratorDialog(
    caseEntity: CaseEntity,
    templates: List<TemplateEntity>,
    onDismiss: () -> Unit,
    onGenerate: (
        template: TemplateEntity,
        variables: Map<String, String>,
        customName: String,
        useAiRefinement: Boolean
    ) -> Unit
) {
    var selectedTemplate by remember(templates) { mutableStateOf(templates.firstOrNull()) }
    var customName by remember { mutableStateOf("") }
    var useAi by remember { mutableStateOf(true) }
    val variableValues = remember { mutableStateMapOf<String, String>() }

    // Pre-populate known case fields when template changes
    val currentTpl = selectedTemplate
    val varList = remember(currentTpl?.id) {
        currentTpl?.variablesCsv?.split(",")?.map { it.trim() }?.filter { it.isNotBlank() }.orEmpty()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Generar Documento desde Plantilla", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (templates.isEmpty()) {
                    Text("Cargando plantillas jurídicas...", fontSize = 12.sp)
                } else {
                    Text("Seleccione plantilla:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    templates.forEach { tpl ->
                        FilterChip(
                            selected = currentTpl?.id == tpl.id,
                            onClick = {
                                selectedTemplate = tpl
                                variableValues.clear()
                                variableValues["CLIENTE"] = caseEntity.clientName
                                variableValues["DEMANDADO"] = caseEntity.counterpartyName
                                variableValues["JUZGADO"] = caseEntity.court
                                variableValues["CARATULA"] = caseEntity.title
                                variableValues["EXPEDIENTE_NRO"] = caseEntity.caseNumber
                                variableValues["CIUDAD"] = "Asunción"
                            },
                            label = { Text(tpl.nombre, fontSize = 11.sp, maxLines = 1) }
                        )
                    }

                    OutlinedTextField(
                        value = customName,
                        onValueChange = { customName = it },
                        label = { Text("Nombre del documento resultante") },
                        placeholder = { Text(currentTpl?.nombre ?: "Escrito procesal") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Asistencia IA (Gemini)", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Text("Pulir redacción forense paraguaya antes de revisión", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(checked = useAi, onCheckedChange = { useAi = it })
                    }

                    Text("Variables de la plantilla:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    varList.forEach { key ->
                        OutlinedTextField(
                            value = variableValues[key] ?: "",
                            onValueChange = { variableValues[key] = it },
                            label = { Text(key) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (currentTpl != null) {
                        onGenerate(currentTpl, variableValues.toMap(), customName, useAi)
                        onDismiss()
                    }
                },
                enabled = currentTpl != null
            ) {
                Text("Generar Borrador")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}

@Composable
fun DocumentEditorVersionDialog(
    document: DocumentEntity,
    allCaseDocuments: List<DocumentEntity>,
    onDismiss: () -> Unit,
    onSaveNewVersion: (DocumentEntity, String) -> Unit,
    onRestoreVersion: (DocumentEntity, Int) -> Unit,
    onApprove: (DocumentEntity) -> Unit,
    onExportPdf: (DocumentEntity) -> Unit,
    onExportDocx: (DocumentEntity) -> Unit
) {
    var editedContent by remember(document.id) { mutableStateOf(document.contenido) }
    var compareWithDoc by remember { mutableStateOf<DocumentEntity?>(null) }

    val relatedVersions = remember(allCaseDocuments, document) {
        val rootId = document.parentDocId.ifBlank { document.id }
        allCaseDocuments.filter {
            it.id == rootId || it.parentDocId == rootId || it.nombre == document.nombre
        }.sortedByDescending { it.version }
    }
    val maxVersion = relatedVersions.maxOfOrNull { it.version } ?: document.version

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text("${document.nombre} (v${document.version})", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("Estado: ${document.estadoRevision} • SHA-256: ${document.sha256Hash.take(12)}...", fontSize = 10.sp, fontFamily = FontFamily.Monospace)
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedButton(onClick = { onExportPdf(document) }, modifier = Modifier.weight(1f)) {
                        Text("PDF", fontSize = 11.sp)
                    }
                    OutlinedButton(onClick = { onExportDocx(document) }, modifier = Modifier.weight(1f)) {
                        Text("DOCX", fontSize = 11.sp)
                    }
                    if (document.estadoRevision != "REVISADO_APROBADO") {
                        Button(onClick = { onApprove(document) }, modifier = Modifier.weight(1f)) {
                            Text("Aprobar", fontSize = 11.sp)
                        }
                    }
                }

                OutlinedTextField(
                    value = editedContent,
                    onValueChange = { editedContent = it },
                    label = { Text("Contenido editable (para revisión profesional)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )

                Button(
                    onClick = {
                        onSaveNewVersion(document, editedContent)
                        onDismiss()
                    },
                    enabled = editedContent.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Guardar como Nueva Versión (v${document.version + 1})")
                }

                if (relatedVersions.size > 1) {
                    Text("Historial y Comparación de Versiones:", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    relatedVersions.forEach { ver ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("v${ver.version} • ${ver.estadoRevision}", fontWeight = FontWeight.SemiBold, fontSize = 11.sp)
                                    Text("${ver.contenido.length} caracteres", fontSize = 10.sp)
                                }
                                IconButton(onClick = { compareWithDoc = if (compareWithDoc?.id == ver.id) null else ver }) {
                                    Icon(Icons.Default.CompareArrows, contentDescription = "Comparar", modifier = Modifier.size(18.dp))
                                }
                                if (ver.id != document.id) {
                                    IconButton(onClick = {
                                        onRestoreVersion(ver, maxVersion)
                                        onDismiss()
                                    }) {
                                        Icon(Icons.Default.Restore, contentDescription = "Restaurar", modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }
                    }
                }

                compareWithDoc?.let { other ->
                    val currentLines = editedContent.lines().toSet()
                    val otherLines = other.contenido.lines().toSet()
                    val added = (currentLines - otherLines).take(5)
                    val removed = (otherLines - currentLines).take(5)
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text("Comparación v${document.version} vs v${other.version}:", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            added.forEach { line ->
                                if (line.isNotBlank()) Text("+ $line", fontSize = 10.sp, color = Color(0xFF047857))
                            }
                            removed.forEach { line ->
                                if (line.isNotBlank()) Text("- $line", fontSize = 10.sp, color = Color(0xFFB91C1C))
                            }
                            if (added.isEmpty() && removed.isEmpty()) {
                                Text("Sin diferencias de texto entre ambas versiones.", fontSize = 10.sp)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Cerrar") }
        }
    )
}

@Composable
fun ContractAnalysisDialog(
    initialTitle: String,
    initialText: String,
    existingAnalyses: List<ContractAnalysisEntity>,
    selectedFindings: List<ContractFindingEntity>,
    isAnalyzing: Boolean,
    onSelectAnalysis: (String) -> Unit,
    onRunAnalysis: (docName: String, text: String) -> Unit,
    onMarkReviewed: (ContractAnalysisEntity) -> Unit,
    onDismiss: () -> Unit
) {
    var docName by remember { mutableStateOf(initialTitle) }
    var contractText by remember { mutableStateOf(initialText) }
    var activeAnalysisId by remember(existingAnalyses) { mutableStateOf(existingAnalyses.firstOrNull()?.id) }

    val activeAnalysis = existingAnalyses.firstOrNull { it.id == activeAnalysisId }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Análisis Contractual con IA (HU-009 / HU-010)", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = docName,
                    onValueChange = { docName = it },
                    label = { Text("Nombre del contrato") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = contractText,
                    onValueChange = { contractText = it },
                    label = { Text("Texto del contrato a analizar *") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                )
                Button(
                    onClick = { onRunAnalysis(docName.ifBlank { "Contrato" }, contractText) },
                    enabled = contractText.isNotBlank() && !isAnalyzing,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (isAnalyzing) "Analizando cláusulas..." else "Ejecutar Análisis de Riesgos")
                }

                if (existingAnalyses.isNotEmpty()) {
                    Text("Reportes Generados:", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    existingAnalyses.forEach { a ->
                        FilterChip(
                            selected = activeAnalysisId == a.id,
                            onClick = {
                                activeAnalysisId = a.id
                                onSelectAnalysis(a.id)
                            },
                            label = { Text("${a.nombreDocumento} (${a.riesgoGeneral})", fontSize = 11.sp, maxLines = 1) }
                        )
                    }
                }

                activeAnalysis?.let { analysis ->
                    val riskEnum = runCatching { RiskLevel.valueOf(analysis.riesgoGeneral) }.getOrDefault(RiskLevel.MEDIO)
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(riskEnum.colorHex).copy(alpha = 0.1f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Warning, contentDescription = null, tint = Color(riskEnum.colorHex), modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Riesgo General: ${riskEnum.label}", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color(riskEnum.colorHex))
                            }
                            Text(analysis.resumen, fontSize = 12.sp)
                            Text("Recomendaciones: ${analysis.recomendaciones}", fontSize = 11.sp, fontWeight = FontWeight.Medium)
                            if (!analysis.revisadoPorAbogado) {
                                OutlinedButton(onClick = { onMarkReviewed(analysis) }, modifier = Modifier.fillMaxWidth()) {
                                    Text("Marcar como Revisado por Abogado", fontSize = 11.sp)
                                }
                            } else {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF10B981), modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Revisado y aprobado por profesional", fontSize = 11.sp, color = Color(0xFF10B981), fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }

                    selectedFindings.forEach { finding ->
                        val fRisk = runCatching { RiskLevel.valueOf(finding.nivelRiesgo) }.getOrDefault(RiskLevel.MEDIO)
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(fRisk.colorHex).copy(alpha = 0.08f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("[${finding.nivelRiesgo}] ${finding.tipo}", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color(fRisk.colorHex))
                                if (finding.clausulaFragmento.isNotBlank()) {
                                    Text("\"${finding.clausulaFragmento}\"", fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                                }
                                Text(finding.descripcion, fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Cerrar") }
        }
    )
}
