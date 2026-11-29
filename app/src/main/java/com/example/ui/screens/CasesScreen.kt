package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.CaseEntity
import com.example.data.local.ClientEntity
import com.example.data.local.ContractAnalysisEntity
import com.example.data.local.ContractFindingEntity
import com.example.data.local.ConversationEntity
import com.example.data.local.DocumentEntity
import com.example.data.local.TemplateEntity
import com.example.data.model.CaseStatus
import com.example.data.model.DocumentReviewStatus
import com.example.data.model.LegalField

@Composable
fun CasesScreen(
    cases: List<CaseEntity>,
    clients: List<ClientEntity>,
    caseDocuments: List<DocumentEntity>,
    caseConversations: List<ConversationEntity>,
    templates: List<TemplateEntity>,
    contractAnalyses: List<ContractAnalysisEntity>,
    selectedFindings: List<ContractFindingEntity>,
    isAnalyzingContract: Boolean,
    isGeneratingDocument: Boolean,
    searchQuery: String,
    statusFilter: CaseStatus?,
    selectedCase: CaseEntity?,
    showNewCaseDialog: Boolean,
    onSearchChanged: (String) -> Unit,
    onStatusFilterSelected: (CaseStatus?) -> Unit,
    onSelectCase: (CaseEntity?) -> Unit,
    onOpenNewCaseDialog: () -> Unit,
    onCloseNewCaseDialog: () -> Unit,
    onCreateCase: (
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
    ) -> Unit,
    onCloseCase: (CaseEntity) -> Unit,
    onDeleteCase: (CaseEntity) -> Unit,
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
    onDeleteClient: (ClientEntity) -> Unit,
    onAttachDocument: (caseId: String, uri: Uri) -> Unit,
    onGenerateDocument: (CaseEntity, TemplateEntity, Map<String, String>, String, Boolean) -> Unit,
    onSaveDocumentVersion: (DocumentEntity, String) -> Unit,
    onRestoreDocumentVersion: (DocumentEntity, Int) -> Unit,
    onApproveDocument: (DocumentEntity) -> Unit,
    onDeleteDocument: (DocumentEntity) -> Unit,
    onExportDocPdf: (DocumentEntity) -> Unit,
    onExportDocx: (DocumentEntity) -> Unit,
    onSelectAnalysis: (String) -> Unit,
    onAnalyzeContractText: (docId: String, docName: String, text: String) -> Unit,
    onMarkContractReviewed: (ContractAnalysisEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    var showClientsDialog by remember { mutableStateOf(false) }

    val filteredCases = cases.filter { caseItem ->
        val matchesStatus = statusFilter == null || caseItem.status == statusFilter.name
        val matchesQuery = if (searchQuery.isBlank()) true else {
            caseItem.title.contains(searchQuery, ignoreCase = true) ||
                caseItem.caseNumber.contains(searchQuery, ignoreCase = true) ||
                caseItem.clientName.contains(searchQuery, ignoreCase = true) ||
                caseItem.counterpartyName.contains(searchQuery, ignoreCase = true) ||
                caseItem.court.contains(searchQuery, ignoreCase = true)
        }
        matchesStatus && matchesQuery
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onOpenNewCaseDialog,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.testTag("add_case_fab")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Nuevo Expediente")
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
            // Header Search & Filters
            Surface(
                tonalElevation = 2.dp,
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChanged,
                        placeholder = { Text("Buscar expediente por carátula, parte, N°...") },
                        leadingIcon = {
                            Icon(Icons.Default.Search, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        },
                        trailingIcon = {
                            if (searchQuery.isNotBlank()) {
                                IconButton(onClick = { onSearchChanged("") }) {
                                    Icon(Icons.Default.Close, contentDescription = "Limpiar")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("case_search_input")
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Status filter chips
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = statusFilter == null,
                            onClick = { onStatusFilterSelected(null) },
                            label = { Text("Todos (${cases.size})") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                        CaseStatus.entries.forEach { status ->
                            val count = cases.count { it.status == status.name }
                            FilterChip(
                                selected = statusFilter == status,
                                onClick = { onStatusFilterSelected(if (statusFilter == status) null else status) },
                                label = { Text("${status.label} ($count)") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(status.colorHex),
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }

            // Results count, CRM button & security note
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "${filteredCases.size} causas",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    FilterChip(
                        selected = false,
                        onClick = { showClientsDialog = true },
                        label = { Text("Clientes/CRM (${clients.size})", fontSize = 11.sp) },
                        leadingIcon = {
                            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(14.dp))
                        },
                        modifier = Modifier.testTag("crm_clients_button")
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Shield,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = Color(0xFF10B981)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "SHA-256 E2EE",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF10B981)
                    )
                }
            }

            if (filteredCases.isEmpty()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Sin expedientes registrados",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                        Text(
                            text = "Cree un cliente en 'Clientes/CRM' y presione '+' para abrir su primer expediente real con documentos, plantillas, consultas IA y plazos.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredCases, key = { it.id }) { caseItem ->
                        CaseCard(
                            caseEntity = caseItem,
                            onClick = { onSelectCase(caseItem) }
                        )
                    }
                    item { Spacer(modifier = Modifier.height(72.dp)) }
                }
            }
        }
    }

    if (showClientsDialog) {
        ClientsCrmDialog(
            clients = clients,
            onDismiss = { showClientsDialog = false },
            onSaveClient = onSaveClient,
            onDeleteClient = onDeleteClient
        )
    }

    if (selectedCase != null) {
        CaseDetailDialog(
            caseEntity = selectedCase,
            caseDocuments = caseDocuments,
            caseConversations = caseConversations,
            templates = templates,
            contractAnalyses = contractAnalyses,
            selectedFindings = selectedFindings,
            isAnalyzingContract = isAnalyzingContract,
            isGeneratingDocument = isGeneratingDocument,
            onDismiss = { onSelectCase(null) },
            onCloseCase = { onCloseCase(selectedCase) },
            onDelete = {
                onDeleteCase(selectedCase)
                onSelectCase(null)
            },
            onAttachDocument = { uri -> onAttachDocument(selectedCase.id, uri) },
            onGenerateDocument = { tpl, vars, name, useAi ->
                onGenerateDocument(selectedCase, tpl, vars, name, useAi)
            },
            onSaveDocumentVersion = onSaveDocumentVersion,
            onRestoreDocumentVersion = onRestoreDocumentVersion,
            onApproveDocument = onApproveDocument,
            onDeleteDocument = onDeleteDocument,
            onExportDocPdf = onExportDocPdf,
            onExportDocx = onExportDocx,
            onSelectAnalysis = onSelectAnalysis,
            onAnalyzeContractText = onAnalyzeContractText,
            onMarkContractReviewed = onMarkContractReviewed
        )
    }

    if (showNewCaseDialog) {
        NewCaseDialog(
            clients = clients,
            onDismiss = onCloseNewCaseDialog,
            onConfirm = onCreateCase
        )
    }
}

@Composable
fun CaseCard(
    caseEntity: CaseEntity,
    onClick: () -> Unit
) {
    val statusEnum = runCatching { CaseStatus.valueOf(caseEntity.status) }.getOrDefault(CaseStatus.ABIERTO)

    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = caseEntity.caseNumber,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.primary
                )

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(statusEnum.colorHex).copy(alpha = 0.15f)
                ) {
                    Text(
                        text = statusEnum.label,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(statusEnum.colorHex),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = caseEntity.title,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 19.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Gavel,
                    contentDescription = null,
                    modifier = Modifier.size(13.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${caseEntity.court} (${caseEntity.secretary})",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(13.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${caseEntity.clientName} vs. ${caseEntity.counterpartyName}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(6.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        modifier = Modifier.size(11.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "SHA-256: ${caseEntity.encryptionHash.take(12)}...",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Text(
                    text = "${caseEntity.documentsCount} docs",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun CaseDetailDialog(
    caseEntity: CaseEntity,
    caseDocuments: List<DocumentEntity>,
    caseConversations: List<ConversationEntity>,
    templates: List<TemplateEntity>,
    contractAnalyses: List<ContractAnalysisEntity>,
    selectedFindings: List<ContractFindingEntity>,
    isAnalyzingContract: Boolean,
    isGeneratingDocument: Boolean,
    onDismiss: () -> Unit,
    onCloseCase: () -> Unit,
    onDelete: () -> Unit,
    onAttachDocument: (Uri) -> Unit,
    onGenerateDocument: (TemplateEntity, Map<String, String>, String, Boolean) -> Unit,
    onSaveDocumentVersion: (DocumentEntity, String) -> Unit,
    onRestoreDocumentVersion: (DocumentEntity, Int) -> Unit,
    onApproveDocument: (DocumentEntity) -> Unit,
    onDeleteDocument: (DocumentEntity) -> Unit,
    onExportDocPdf: (DocumentEntity) -> Unit,
    onExportDocx: (DocumentEntity) -> Unit,
    onSelectAnalysis: (String) -> Unit,
    onAnalyzeContractText: (docId: String, docName: String, text: String) -> Unit,
    onMarkContractReviewed: (ContractAnalysisEntity) -> Unit
) {
    val statusEnum = runCatching { CaseStatus.valueOf(caseEntity.status) }.getOrDefault(CaseStatus.ABIERTO)
    val fieldEnum = runCatching { LegalField.valueOf(caseEntity.legalField) }.getOrDefault(LegalField.CIVIL_COMERCIAL)

    var selectedTab by remember { mutableIntStateOf(0) }
    var docSearchQuery by remember { mutableStateOf("") }
    var showTemplateDialog by remember { mutableStateOf(false) }
    var editingDoc by remember { mutableStateOf<DocumentEntity?>(null) }
    var analyzingTargetDoc by remember { mutableStateOf<DocumentEntity?>(null) }
    var showContractDialog by remember { mutableStateOf(false) }

    val docPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            onAttachDocument(uri)
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = caseEntity.caseNumber,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 16.sp
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Cerrar")
                    }
                }
                Text(
                    text = caseEntity.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        "Resumen",
                        "Documentos (${caseDocuments.size})",
                        "Contratos IA",
                        "Consultas (${caseConversations.size})"
                    ).forEachIndexed { idx, label ->
                        FilterChip(
                            selected = selectedTab == idx,
                            onClick = { selectedTab = idx },
                            label = { Text(label, fontSize = 11.sp) }
                        )
                    }
                }

                when (selectedTab) {
                    0 -> {
                        DetailRow("Juzgado", caseEntity.court)
                        DetailRow("Secretaría", caseEntity.secretary)
                        DetailRow("Juez / Actuario", caseEntity.judge)
                        DetailRow("Cliente", caseEntity.clientName)
                        DetailRow("Contraparte", caseEntity.counterpartyName)
                        DetailRow("Fuero Jurídico", fieldEnum.displayName)
                        DetailRow("Estado Procesal", statusEnum.label)

                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Notas y Observaciones:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = caseEntity.notes.ifBlank { "Sin notas registradas." },
                                fontSize = 12.sp,
                                modifier = Modifier.padding(8.dp)
                            )
                        }

                        if (caseEntity.status != CaseStatus.CONCLUIDO.name) {
                            OutlinedButton(
                                onClick = onCloseCase,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Cerrar Expediente (Concluido)", fontSize = 12.sp)
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("Integridad Criptográfica SHA-256:", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                                Text(
                                    text = caseEntity.encryptionHash,
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }

                    1 -> {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            OutlinedButton(
                                onClick = {
                                    docPickerLauncher.launch(
                                        arrayOf(
                                            "application/pdf",
                                            "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                                            "text/plain"
                                        )
                                    )
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.AttachFile, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Subir PDF/DOCX", fontSize = 11.sp)
                            }
                            Button(
                                onClick = { showTemplateDialog = true },
                                enabled = !isGeneratingDocument,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isGeneratingDocument) "Creando..." else "Plantilla IA", fontSize = 11.sp)
                            }
                        }

                        OutlinedTextField(
                            value = docSearchQuery,
                            onValueChange = { docSearchQuery = it },
                            placeholder = { Text("Buscar documento en este expediente...", fontSize = 11.sp) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        val filteredDocs = caseDocuments.filter {
                            docSearchQuery.isBlank() ||
                                it.nombre.contains(docSearchQuery, ignoreCase = true) ||
                                it.contenido.contains(docSearchQuery, ignoreCase = true)
                        }

                        if (filteredDocs.isEmpty()) {
                            Text("No hay documentos asociados a este expediente.", fontSize = 12.sp)
                        } else {
                            filteredDocs.forEach { doc ->
                                val revEnum = runCatching { DocumentReviewStatus.valueOf(doc.estadoRevision) }
                                    .getOrDefault(DocumentReviewStatus.BORRADOR_IA)
                                val badgeColor = when (revEnum) {
                                    DocumentReviewStatus.REVISADO_APROBADO -> Color(0xFF10B981)
                                    DocumentReviewStatus.BORRADOR_IA -> Color(0xFFF59E0B)
                                    DocumentReviewStatus.ADJUNTO_ORIGINAL -> MaterialTheme.colorScheme.primary
                                }
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text("${doc.nombre} (v${doc.version})", fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(1f))
                                            Surface(shape = RoundedCornerShape(4.dp), color = badgeColor.copy(alpha = 0.16f)) {
                                                Text(
                                                    text = revEnum.label,
                                                    fontSize = 9.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = badgeColor,
                                                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            TextButton(onClick = { editingDoc = doc }) { Text("Editar / Versiones", fontSize = 11.sp) }
                                            TextButton(onClick = { onExportDocPdf(doc) }) { Text("PDF", fontSize = 11.sp) }
                                            TextButton(onClick = { onExportDocx(doc) }) { Text("DOCX", fontSize = 11.sp) }
                                            IconButton(onClick = { onDeleteDocument(doc) }) {
                                                Icon(Icons.Default.Delete, contentDescription = "Eliminar doc", tint = Color(0xFFEF4444), modifier = Modifier.size(16.dp))
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    2 -> {
                        Button(
                            onClick = {
                                analyzingTargetDoc = caseDocuments.firstOrNull()
                                showContractDialog = true
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.Warning, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Abrir Analizador de Contratos IA", fontSize = 12.sp)
                        }

                        if (contractAnalyses.isEmpty()) {
                            Text("No hay análisis contractuales registrados todavía.", fontSize = 12.sp)
                        } else {
                            contractAnalyses.take(5).forEach { analysis ->
                                Card(
                                    onClick = {
                                        onSelectAnalysis(analysis.id)
                                        showContractDialog = true
                                    },
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Text("${analysis.nombreDocumento} • Riesgo ${analysis.riesgoGeneral}", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text(analysis.resumen, fontSize = 11.sp, maxLines = 2)
                                    }
                                }
                            }
                        }
                    }

                    3 -> {
                        if (caseConversations.isEmpty()) {
                            Text("Sin consultas de chat guardadas en este expediente. Use 'Guardar Consulta' en el Asistente IA.", fontSize = 12.sp)
                        } else {
                            caseConversations.forEach { conv ->
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Text(conv.titulo, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text("Consulta vinculada al expediente", fontSize = 10.sp, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Cerrar")
            }
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDelete,
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFEF4444))
            ) {
                Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Eliminar")
            }
        }
    )

    if (showTemplateDialog) {
        TemplateGeneratorDialog(
            caseEntity = caseEntity,
            templates = templates,
            onDismiss = { showTemplateDialog = false },
            onGenerate = onGenerateDocument
        )
    }

    editingDoc?.let { doc ->
        DocumentEditorVersionDialog(
            document = doc,
            allCaseDocuments = caseDocuments,
            onDismiss = { editingDoc = null },
            onSaveNewVersion = onSaveDocumentVersion,
            onRestoreVersion = onRestoreDocumentVersion,
            onApprove = {
                onApproveDocument(it)
                editingDoc = null
            },
            onExportPdf = onExportDocPdf,
            onExportDocx = onExportDocx
        )
    }

    if (showContractDialog) {
        ContractAnalysisDialog(
            initialTitle = analyzingTargetDoc?.nombre ?: "Contrato - ${caseEntity.caseNumber}",
            initialText = analyzingTargetDoc?.contenido ?: "",
            existingAnalyses = contractAnalyses,
            selectedFindings = selectedFindings,
            isAnalyzing = isAnalyzingContract,
            onSelectAnalysis = onSelectAnalysis,
            onRunAnalysis = { docName, text ->
                onAnalyzeContractText(analyzingTargetDoc?.id ?: "", docName, text)
            },
            onMarkReviewed = onMarkContractReviewed,
            onDismiss = { showContractDialog = false }
        )
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun NewCaseDialog(
    clients: List<ClientEntity>,
    onDismiss: () -> Unit,
    onConfirm: (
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
    ) -> Unit
) {
    var caseNumber by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var court by remember { mutableStateOf("Juzgado de Primera Instancia - Capital") }
    var secretary by remember { mutableStateOf("Secretaría N° 1") }
    var judge by remember { mutableStateOf("") }
    var selectedClientId by remember { mutableStateOf(clients.firstOrNull()?.id ?: "") }
    var clientName by remember {
        mutableStateOf(
            clients.firstOrNull()?.let { "${it.nombre} ${it.apellido}".trim() } ?: ""
        )
    }
    var counterparty by remember { mutableStateOf("") }
    var selectedField by remember { mutableStateOf(LegalField.CIVIL_COMERCIAL) }
    var selectedStatus by remember { mutableStateOf(CaseStatus.ABIERTO) }
    var notes by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Registrar Nuevo Expediente",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (clients.isNotEmpty()) {
                    Text("Seleccionar Cliente Registrado:", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        clients.forEach { c ->
                            FilterChip(
                                selected = selectedClientId == c.id,
                                onClick = {
                                    selectedClientId = c.id
                                    clientName = "${c.nombre} ${c.apellido}".trim()
                                },
                                label = { Text("${c.nombre} ${c.apellido}".trim(), fontSize = 11.sp) }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = caseNumber,
                    onValueChange = { caseNumber = it },
                    label = { Text("Número y Año (ej: N° 195/2026)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Carátula del Juicio *") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = clientName,
                    onValueChange = { clientName = it },
                    label = { Text("Nombre del Cliente *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = counterparty,
                    onValueChange = { counterparty = it },
                    label = { Text("Contraparte / Demandado") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Text("Materia / Fuero:", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    LegalField.entries.forEach { field ->
                        FilterChip(
                            selected = selectedField == field,
                            onClick = { selectedField = field },
                            label = { Text(field.displayName, fontSize = 10.sp) }
                        )
                    }
                }

                OutlinedTextField(
                    value = court,
                    onValueChange = { court = it },
                    label = { Text("Juzgado / Circunscripción") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = secretary,
                    onValueChange = { secretary = it },
                    label = { Text("Secretaría") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notas de Estado y Plazos") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank() && clientName.isNotBlank()) {
                        onConfirm(
                            caseNumber,
                            title,
                            court,
                            secretary,
                            judge,
                            selectedClientId,
                            clientName,
                            counterparty,
                            selectedField,
                            selectedStatus,
                            notes
                        )
                    }
                },
                enabled = title.isNotBlank() && clientName.isNotBlank()
            ) {
                Text("Guardar Expediente")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
