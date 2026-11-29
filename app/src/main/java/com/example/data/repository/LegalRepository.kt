package com.example.data.repository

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
import com.example.data.local.LexiaDao
import com.example.data.local.MessageEntity
import com.example.data.local.NormativaEntity
import com.example.data.local.TemplateEntity
import com.example.data.local.UserEntity
import com.example.data.model.AnalysisOption
import com.example.data.model.ChatMessage
import com.example.data.model.DocumentReviewStatus
import com.example.data.model.LawArticle
import com.example.data.model.LegalField
import com.example.data.model.PendingChatAttachment
import com.example.data.model.StructuredLegalAnswer
import com.example.data.remote.ContractAnalysisOutput
import com.example.data.remote.FirestoreRepository
import com.example.data.remote.GeneratedAudioPayload
import com.example.data.remote.LegalAiService
import com.example.data.remote.LegalRagEngine
import com.example.data.remote.LegalStreamEvent
import com.example.data.security.SecurityManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.util.UUID

class LegalRepository(
    private val dao: LexiaDao,
    private val firestore: FirestoreRepository? = null,
    private val aiService: LegalAiService = LegalAiService()
) {

    val allClients: Flow<List<ClientEntity>> = dao.getAllClients()
    val allCases: Flow<List<CaseEntity>> = dao.getAllCases()
    val allDeadlines: Flow<List<DeadlineEntity>> = dao.getAllDeadlines()
    val allDocuments: Flow<List<DocumentEntity>> = dao.getAllDocuments()
    val allTemplates: Flow<List<TemplateEntity>> = dao.getAllTemplates()
    val allConversations: Flow<List<ConversationEntity>> = dao.getAllConversations()
    val allNormativas: Flow<List<NormativaEntity>> = dao.getAllNormativas()
    val allJurisprudencias: Flow<List<JurisprudenciaEntity>> = dao.getAllJurisprudencias()
    val allAlerts: Flow<List<AlertEntity>> = dao.getAllAlerts()
    val allContractAnalyses: Flow<List<ContractAnalysisEntity>> = dao.getAllContractAnalyses()
    val allAuditLogs: Flow<List<AuditLogEntity>> = dao.getAllAuditLogs()

    fun observeUser(userId: String): Flow<UserEntity?> = dao.observeUser(userId)
    fun observeDocumentsByCase(caseId: String): Flow<List<DocumentEntity>> = dao.getDocumentsByCase(caseId)
    fun observeConversationsByCase(caseId: String): Flow<List<ConversationEntity>> = dao.getConversationsByCase(caseId)
    fun observeMessagesByConversation(convId: String): Flow<List<MessageEntity>> = dao.getMessagesByConversation(convId)
    fun observeFindingsForAnalysis(analysisId: String): Flow<List<ContractFindingEntity>> = dao.getFindingsForAnalysis(analysisId)

    /**
     * Seeds only authentic Paraguayan normative references, CSJ jurisprudence references,
     * and legal document templates. Never seeds fictional judicial cases or deadlines.
     */
    suspend fun seedNormativeCatalogIfNeeded() {
        if (dao.getAllNormativas().first().isEmpty()) {
            dao.insertNormativas(ParaguayanLawData.seedNormativas)
        }
        if (dao.getAllJurisprudencias().first().isEmpty()) {
            dao.insertJurisprudencias(ParaguayanLawData.seedJurisprudencias)
        }
        if (dao.getAllTemplates().first().isEmpty()) {
            dao.insertTemplates(ParaguayanLawData.paraguayanTemplates)
        }
    }

    suspend fun syncUserProfile(uid: String, nombre: String, email: String, rol: String): UserEntity {
        val remote = firestore?.ensureUserProfile(nombre, email, rol)?.getOrNull()
        val entity = remote ?: UserEntity(
            id = uid,
            nombre = nombre.ifBlank { "Usuario LexiaPy" },
            apellido = "",
            email = email,
            rol = rol,
            estado = "ACTIVO"
        )
        dao.insertUser(entity)
        return entity
    }

    suspend fun startCloudSync() {
        val remote = firestore ?: return
        // Collect remote snapshots into Room when signed in (call inside dedicated ViewModel coroutines)
        val remoteClients = remote.observeClients().first()
        remoteClients.forEach { dao.insertClient(it) }
    }

    fun observeRemoteClients(): Flow<List<ClientEntity>>? = firestore?.observeClients()
    fun observeRemoteCases(): Flow<List<CaseEntity>>? = firestore?.observeCases()
    fun observeRemoteDocuments(): Flow<List<DocumentEntity>>? = firestore?.observeDocuments()
    fun observeRemoteEvents(): Flow<List<DeadlineEntity>>? = firestore?.observeEvents()

    suspend fun cacheRemoteClients(items: List<ClientEntity>) {
        items.forEach { dao.insertClient(it) }
    }

    suspend fun cacheRemoteCases(items: List<CaseEntity>) {
        if (items.isNotEmpty()) dao.insertCases(items)
    }

    suspend fun cacheRemoteDocuments(items: List<DocumentEntity>) {
        items.forEach { dao.insertDocument(it) }
    }

    suspend fun cacheRemoteEvents(items: List<DeadlineEntity>) {
        if (items.isNotEmpty()) dao.insertDeadlines(items)
    }

    // --- Clients / CRM ---
    suspend fun saveClient(client: ClientEntity, isUpdate: Boolean = false): Result<Unit> {
        dao.insertClient(client)
        val cloudResult = firestore?.saveClient(client, isUpdate) ?: Result.success(Unit)
        recordAudit(
            userId = "local",
            accion = if (isUpdate) "ACTUALIZAR_CLIENTE" else "CREAR_CLIENTE",
            modulo = "CRM_CLIENTES",
            detalle = "Cliente ${client.nombre} ${client.apellido} (${client.estadoCrm})"
        )
        return cloudResult
    }

    suspend fun deleteClient(client: ClientEntity): Result<Unit> {
        dao.deleteClient(client)
        return firestore?.deleteClient(client.id) ?: Result.success(Unit)
    }

    // --- Cases ---
    suspend fun addCase(caseEntity: CaseEntity): Result<Unit> {
        dao.insertCase(caseEntity)
        val cloudResult = firestore?.createCase(caseEntity) ?: Result.success(Unit)
        recordAudit(
            userId = "local",
            accion = "CREAR_EXPEDIENTE",
            modulo = "EXPEDIENTES",
            detalle = "Expediente ${caseEntity.caseNumber} (${caseEntity.status})"
        )
        return cloudResult
    }

    suspend fun updateCase(caseEntity: CaseEntity): Result<Unit> {
        dao.updateCase(caseEntity)
        val cloudResult = firestore?.updateCase(caseEntity) ?: Result.success(Unit)
        recordAudit(
            userId = "local",
            accion = "ACTUALIZAR_EXPEDIENTE",
            modulo = "EXPEDIENTES",
            detalle = "Expediente ${caseEntity.caseNumber} -> ${caseEntity.status}"
        )
        return cloudResult
    }

    suspend fun deleteCase(caseEntity: CaseEntity): Result<Unit> {
        dao.deleteCase(caseEntity)
        val cloudResult = firestore?.deleteCase(caseEntity.id) ?: Result.success(Unit)
        recordAudit(
            userId = "local",
            accion = "ELIMINAR_EXPEDIENTE",
            modulo = "EXPEDIENTES",
            detalle = "Expediente eliminado: ${caseEntity.caseNumber}"
        )
        return cloudResult
    }

    // --- Documents & Versioning (HU-004, HU-005, HU-006) ---
    suspend fun saveDocument(doc: DocumentEntity, isUpdate: Boolean = false): Result<Unit> {
        dao.insertDocument(doc)
        if (doc.expedienteId.isNotBlank()) {
            dao.refreshCaseDocumentCount(doc.expedienteId)
        }
        val cloudResult = firestore?.saveDocument(doc, isUpdate) ?: Result.success(Unit)
        recordAudit(
            userId = "local",
            accion = if (isUpdate) "ACTUALIZAR_DOCUMENTO" else "GUARDAR_DOCUMENTO",
            modulo = "DOCUMENTOS",
            detalle = "${doc.nombre} v${doc.version} (${doc.estadoRevision})"
        )
        return cloudResult
    }

    suspend fun createDocumentVersion(baseDoc: DocumentEntity, newContent: String): Result<DocumentEntity> {
        val nextVersion = baseDoc.version + 1
        val newHash = SecurityManager.generateSha256Checksum("$newContent-${System.currentTimeMillis()}")
        val versioned = baseDoc.copy(
            id = UUID.randomUUID().toString(),
            version = nextVersion,
            contenido = newContent,
            estadoRevision = DocumentReviewStatus.BORRADOR_IA.name,
            sha256Hash = newHash,
            parentDocId = baseDoc.parentDocId.ifBlank { baseDoc.id },
            createdAt = System.currentTimeMillis()
        )
        val res = saveDocument(versioned, isUpdate = false)
        return if (res.isSuccess) Result.success(versioned) else Result.failure(res.exceptionOrNull() ?: Exception("Error al versionar"))
    }

    suspend fun approveDocument(doc: DocumentEntity): Result<DocumentEntity> {
        val updated = doc.copy(
            estadoRevision = DocumentReviewStatus.REVISADO_APROBADO.name,
            sha256Hash = SecurityManager.generateSha256Checksum("${doc.contenido}-APPROVED-${doc.version}")
        )
        val res = saveDocument(updated, isUpdate = true)
        return if (res.isSuccess) Result.success(updated) else Result.failure(res.exceptionOrNull() ?: Exception("Error al aprobar"))
    }

    suspend fun deleteDocument(doc: DocumentEntity): Result<Unit> {
        dao.deleteDocument(doc)
        if (doc.expedienteId.isNotBlank()) {
            dao.refreshCaseDocumentCount(doc.expedienteId)
        }
        return firestore?.deleteDocument(doc.id) ?: Result.success(Unit)
    }

    fun renderTemplate(template: TemplateEntity, variables: Map<String, String>): String {
        var result = template.contenidoTemplate
        variables.forEach { (key, value) ->
            val replacement = value.trim().ifBlank { "[$key]" }
            result = result.replace("{{$key}}", replacement)
        }
        return result
    }

    suspend fun refineDocumentWithAi(
        templateName: String,
        draftBody: String,
        linkedCase: CaseEntity?
    ): Result<String> {
        return aiService.refineDocumentWithAi(templateName, draftBody, linkedCase)
    }

    // --- Conversations (HU-002) ---
    suspend fun saveConsultationToCase(
        caseId: String,
        userId: String,
        title: String,
        chatMessages: List<ChatMessage>
    ): Result<ConversationEntity> {
        val convId = UUID.randomUUID().toString()
        val conversation = ConversationEntity(
            id = convId,
            expedienteId = caseId,
            usuarioId = userId,
            titulo = title.ifBlank { "Consulta Jurídica IA" }.take(200)
        )
        dao.insertConversation(conversation)

        val entities = chatMessages.map { msg ->
            MessageEntity(
                id = UUID.randomUUID().toString(),
                conversacionId = convId,
                rol = if (msg.isFromUser) "user" else "assistant",
                contenido = msg.text,
                citasJoined = msg.citations.joinToString("|"),
                esBorrador = msg.isDraftTemplate,
                createdAt = msg.timestamp
            )
        }
        entities.forEach { dao.insertMessage(it) }

        val cloudResult = firestore?.saveConversationAndMessages(conversation, entities) ?: Result.success(Unit)
        recordAudit(
            userId = userId,
            accion = "GUARDAR_CONSULTA_IA",
            modulo = "CHAT_IA",
            detalle = "Consulta '${conversation.titulo}' vinculada al expediente $caseId"
        )
        return if (cloudResult.isSuccess) Result.success(conversation) else Result.failure(cloudResult.exceptionOrNull() ?: Exception("Error sincronizando consulta"))
    }

    // --- AI Chat Streaming with Hybrid Vector + Lexical RAG ---
    suspend fun streamLegalResponse(
        prompt: String,
        isProfessionalProfile: Boolean,
        linkedCase: CaseEntity? = null
    ): Flow<LegalStreamEvent> {
        val norms = dao.getAllNormativas().first().ifEmpty { ParaguayanLawData.seedNormativas }
        val juris = dao.getAllJurisprudencias().first().ifEmpty { ParaguayanLawData.seedJurisprudencias }
        return aiService.streamLegalConsultation(
            prompt = prompt,
            isProfessionalProfile = isProfessionalProfile,
            normativas = norms,
            jurisprudencias = juris,
            linkedCase = linkedCase
        )
    }

    suspend fun streamAdvancedLegalResponse(
        prompt: String,
        fuero: String,
        analysisOption: AnalysisOption,
        isProfessionalProfile: Boolean,
        conversationHistory: List<Pair<Boolean, String>>,
        linkedCase: CaseEntity? = null,
        attachment: PendingChatAttachment? = null
    ): Flow<LegalStreamEvent> {
        val norms = dao.getAllNormativas().first().ifEmpty { ParaguayanLawData.seedNormativas }
        val juris = dao.getAllJurisprudencias().first().ifEmpty { ParaguayanLawData.seedJurisprudencias }
        val caseDocs = if (linkedCase != null) dao.getDocumentsByCase(linkedCase.id).first() else emptyList()
        val ragMatches = LegalRagEngine.retrieveHybridContext(
            query = prompt,
            normativas = norms,
            jurisprudencias = juris,
            caseDocuments = caseDocs,
            linkedCase = linkedCase,
            fueroFilter = fuero
        )
        return aiService.streamAdvancedLegalConsultation(
            prompt = prompt,
            fuero = fuero,
            analysisOption = analysisOption,
            isProfessionalProfile = isProfessionalProfile,
            ragMatches = ragMatches,
            conversationHistory = conversationHistory,
            linkedCase = linkedCase,
            attachment = attachment
        )
    }

    suspend fun generateStructuredLegalResponse(
        prompt: String,
        fuero: String,
        analysisOption: AnalysisOption,
        isProfessionalProfile: Boolean,
        linkedCase: CaseEntity? = null
    ): Result<Pair<StructuredLegalAnswer, List<String>>> {
        val norms = dao.getAllNormativas().first().ifEmpty { ParaguayanLawData.seedNormativas }
        val juris = dao.getAllJurisprudencias().first().ifEmpty { ParaguayanLawData.seedJurisprudencias }
        val caseDocs = if (linkedCase != null) dao.getDocumentsByCase(linkedCase.id).first() else emptyList()
        val ragMatches = LegalRagEngine.retrieveHybridContext(
            query = prompt,
            normativas = norms,
            jurisprudencias = juris,
            caseDocuments = caseDocs,
            linkedCase = linkedCase,
            fueroFilter = fuero
        )
        val res = aiService.generateStructuredConsultation(
            prompt = prompt,
            fuero = fuero,
            analysisOption = analysisOption,
            isProfessionalProfile = isProfessionalProfile,
            ragMatches = ragMatches,
            linkedCase = linkedCase
        )
        return res.map { answer ->
            val citations = (ragMatches.map { it.citationLabel } + answer.fuentesOficiales).distinct()
            answer to citations
        }
    }

    suspend fun synthesizeLegalSpeech(text: String): Result<GeneratedAudioPayload> {
        return aiService.synthesizeSpeech(text)
    }

    suspend fun createDraftFromChat(
        caseId: String,
        title: String,
        content: String,
        userId: String
    ): Result<DocumentEntity> {
        val cleanTitle = title.trim().ifBlank { "Borrador desde Asistente IA" }.take(140)
        val hash = SecurityManager.generateSha256Checksum("$cleanTitle-$content-${System.currentTimeMillis()}")
        val doc = DocumentEntity(
            id = UUID.randomUUID().toString(),
            expedienteId = caseId.ifBlank { "general" },
            nombre = cleanTitle,
            tipo = "ESCRITO_IA",
            version = 1,
            archivoUrl = "",
            contenido = content,
            estadoRevision = DocumentReviewStatus.BORRADOR_IA.name,
            sha256Hash = hash
        )
        val saveRes = saveDocument(doc, isUpdate = false)
        recordAudit(
            userId = userId,
            accion = "BORRADOR_DESDE_CHAT",
            modulo = "CHAT_IA",
            detalle = "Borrador '$cleanTitle' guardado desde Chat IA"
        )
        return if (saveRes.isSuccess) Result.success(doc) else Result.success(doc)
    }

    // --- Contract Analysis (HU-009, HU-010) ---
    suspend fun analyzeAndSaveContract(
        documentId: String,
        documentName: String,
        contractText: String
    ): Result<Pair<ContractAnalysisEntity, List<ContractFindingEntity>>> {
        val aiResult: Result<ContractAnalysisOutput> = aiService.analyzeContract(documentName, contractText)
        val output = aiResult.getOrElse { return Result.failure(it) }

        val analysisId = UUID.randomUUID().toString()
        val analysisEntity = ContractAnalysisEntity(
            id = analysisId,
            documentoId = documentId,
            nombreDocumento = documentName,
            riesgoGeneral = output.overallRisk,
            resumen = output.summary,
            recomendaciones = output.recommendations,
            revisadoPorAbogado = false
        )
        val findingEntities = output.findings.map { f ->
            ContractFindingEntity(
                id = UUID.randomUUID().toString(),
                analisisId = analysisId,
                tipo = f.findingType,
                nivelRiesgo = f.riskLevel,
                clausulaFragmento = f.clauseExcerpt,
                descripcion = f.description
            )
        }

        dao.insertContractAnalysis(analysisEntity)
        dao.insertFindings(findingEntities)
        firestore?.saveContractAnalysis(analysisEntity, findingEntities)

        recordAudit(
            userId = "local",
            accion = "ANALISIS_CONTRATO",
            modulo = "ANALISIS_CONTRATOS",
            detalle = "Análisis de '$documentName' • Riesgo: ${output.overallRisk} (${findingEntities.size} hallazgos)"
        )

        return Result.success(analysisEntity to findingEntities)
    }

    suspend fun markContractReviewed(analysis: ContractAnalysisEntity): Result<Unit> {
        dao.markContractReviewed(analysis.id, true)
        val res = firestore?.markContractReviewed(analysis.id, true, analysis.recomendaciones) ?: Result.success(Unit)
        recordAudit(
            userId = "local",
            accion = "APROBAR_ANALISIS_CONTRATO",
            modulo = "ANALISIS_CONTRATOS",
            detalle = "Revisión profesional aprobada para ${analysis.nombreDocumento}"
        )
        return res
    }

    // --- Deadlines & Alerts (HU-007, HU-008) ---
    suspend fun addDeadline(deadline: DeadlineEntity): Result<Unit> {
        dao.insertDeadline(deadline)
        val res = firestore?.saveEvent(deadline, isUpdate = false) ?: Result.success(Unit)
        recordAudit(
            userId = "local",
            accion = "AGENDAR_EVENTO",
            modulo = "AGENDA_PLAZOS",
            detalle = "${deadline.eventType}: ${deadline.title} (${deadline.caseTitle})"
        )
        return res
    }

    suspend fun toggleDeadlineCompleted(deadline: DeadlineEntity): Result<Unit> {
        val updated = deadline.copy(isCompleted = !deadline.isCompleted)
        dao.updateDeadline(updated)
        return firestore?.saveEvent(updated, isUpdate = true) ?: Result.success(Unit)
    }

    suspend fun markDeadlineAlertSent(deadline: DeadlineEntity, userId: String, message: String) {
        val updated = deadline.copy(alertSent = true)
        dao.updateDeadline(updated)
        dao.insertAlert(
            AlertEntity(
                id = UUID.randomUUID().toString(),
                eventoId = deadline.id,
                usuarioId = userId,
                diasAntes = deadline.reminderDaysBefore,
                enviada = true,
                mensaje = message
            )
        )
        firestore?.saveEvent(updated, isUpdate = true)
        recordAudit(
            userId = userId,
            accion = "ALERTA_ENVIADA",
            modulo = "AGENDA_PLAZOS",
            detalle = message
        )
    }

    suspend fun deleteDeadline(deadline: DeadlineEntity): Result<Unit> {
        dao.deleteDeadline(deadline)
        return firestore?.deleteEvent(deadline.id) ?: Result.success(Unit)
    }

    // --- Laws Search ---
    fun getAllLaws(): List<LawArticle> = ParaguayanLawData.paraguayanLaws

    fun searchLaws(query: String, fieldFilter: LegalField?): List<LawArticle> {
        return ParaguayanLawData.paraguayanLaws.filter { law ->
            val matchesField = fieldFilter == null || law.field == fieldFilter
            val matchesQuery = if (query.isBlank()) true else {
                law.title.contains(query, ignoreCase = true) ||
                    law.articleNumber.contains(query, ignoreCase = true) ||
                    law.codeName.contains(query, ignoreCase = true) ||
                    law.content.contains(query, ignoreCase = true) ||
                    (law.jurisprudenceQuote?.contains(query, ignoreCase = true) == true)
            }
            matchesField && matchesQuery
        }
    }

    // --- Persistent Audit ---
    suspend fun recordAudit(userId: String, accion: String, modulo: String, detalle: String) {
        val entry = AuditLogEntity(
            id = UUID.randomUUID().toString(),
            usuarioId = userId,
            accion = accion,
            modulo = modulo,
            detalle = detalle
        )
        dao.insertAuditLog(entry)
        firestore?.logAudit(entry)
    }
}
