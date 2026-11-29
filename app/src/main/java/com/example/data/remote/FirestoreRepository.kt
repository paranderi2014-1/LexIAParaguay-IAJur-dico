package com.example.data.remote

import android.content.Context
import com.example.R
import com.example.data.local.AuditLogEntity
import com.example.data.local.CaseEntity
import com.example.data.local.ClientEntity
import com.example.data.local.ContractAnalysisEntity
import com.example.data.local.ContractFindingEntity
import com.example.data.local.ConversationEntity
import com.example.data.local.DeadlineEntity
import com.example.data.local.DocumentEntity
import com.example.data.local.MessageEntity
import com.example.data.local.UserEntity
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class FirestoreRepository(private val db: FirebaseFirestore) {

    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth = Firebase.auth

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("Debe iniciar sesión con Google antes de acceder a Firestore.")
    }

    private fun sanitizeId(raw: String): String {
        val cleaned = raw.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
        return cleaned.take(120).ifBlank { "doc_${System.currentTimeMillis()}" }
    }

    private fun validHash(hash: String): String {
        return if (hash.length >= 16) hash.take(128) else hash.padEnd(16, '0')
    }

    // --- User Profile ---
    suspend fun ensureUserProfile(nombre: String, email: String, rol: String = "Abogado"): Result<UserEntity> {
        var docPath = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            val safeRol = if (rol in setOf("Abogado", "Socio", "Asistente", "Cliente")) rol else "Abogado"
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            val snapshot = docRef.get().await()
            val safeName = nombre.trim().ifBlank { "Usuario LexiaPy" }.take(120)
            val safeEmail = email.trim().ifBlank { "usuario@lexiapy.py" }.take(200)

            val finalRol = if (!snapshot.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "nombre" to safeName,
                    "email" to safeEmail,
                    "rol" to safeRol,
                    "estado" to "ACTIVO",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
                safeRol
            } else {
                docRef.update(
                    mapOf(
                        "nombre" to safeName,
                        "email" to safeEmail,
                        "estado" to "ACTIVO",
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
                snapshot.getString("rol") ?: safeRol
            }

            Result.success(
                UserEntity(
                    id = uid,
                    nombre = safeName,
                    apellido = "",
                    email = safeEmail,
                    rol = finalRol,
                    estado = "ACTIVO"
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    // --- Clients / CRM ---
    fun observeClients(): Flow<List<ClientEntity>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/clients"
        emitAll(
            db.collection("users").document(uid).collection("clients")
                .snapshots()
                .map { snapshot ->
                    snapshot.documents.mapNotNull { doc ->
                        val data = doc.getData(DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) ?: return@mapNotNull null
                        ClientEntity(
                            id = doc.id,
                            nombre = data["nombre"] as? String ?: "",
                            apellido = data["apellido"] as? String ?: "",
                            documento = data["documento"] as? String ?: "",
                            telefono = data["telefono"] as? String ?: "",
                            email = data["email"] as? String ?: "",
                            direccion = data["direccion"] as? String ?: "",
                            tipoCliente = data["tipoCliente"] as? String ?: "PERSONA_FISICA",
                            honorariosGs = (data["honorariosGs"] as? Number)?.toLong() ?: 0L,
                            estadoCrm = data["estadoCrm"] as? String ?: "ACTIVO",
                            createdAt = doc.getTimestamp("createdAt", DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)?.toDate()?.time
                                ?: System.currentTimeMillis()
                        )
                    }
                }
                .catch { error ->
                    rethrowIfCancellationAndLog(error, OperationType.LIST, path, uid)
                    throw error
                }
        )
    }

    suspend fun saveClient(client: ClientEntity, isUpdate: Boolean = false): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/clients"
        return try {
            val uid = requireUserId()
            val cid = sanitizeId(client.id)
            val docRef = db.collection("users").document(uid).collection("clients").document(cid)
            docPath = docRef.path
            val tipo = if (client.tipoCliente in setOf("PERSONA_FISICA", "PERSONA_JURIDICA")) client.tipoCliente else "PERSONA_FISICA"
            val crm = if (client.estadoCrm in setOf("PROSPECTO", "ACTIVO", "COTIZADO", "CERRADO")) client.estadoCrm else "ACTIVO"

            if (!isUpdate) {
                val payload = mapOf<String, Any?>(
                    "userId" to uid,
                    "nombre" to client.nombre.trim().ifBlank { "Sin Nombre" }.take(100),
                    "apellido" to client.apellido.trim().ifBlank { "-" }.take(100),
                    "documento" to client.documento.trim().ifBlank { "S/N" }.take(40),
                    "telefono" to client.telefono.trim().take(40).ifBlank { null },
                    "email" to client.email.trim().take(150).ifBlank { null },
                    "direccion" to client.direccion.trim().take(250).ifBlank { null },
                    "tipoCliente" to tipo,
                    "honorariosGs" to client.honorariosGs.coerceAtLeast(0L),
                    "estadoCrm" to crm,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                docRef.set(payload).await()
            } else {
                val updates = mapOf<String, Any?>(
                    "nombre" to client.nombre.trim().ifBlank { "Sin Nombre" }.take(100),
                    "apellido" to client.apellido.trim().ifBlank { "-" }.take(100),
                    "documento" to client.documento.trim().ifBlank { "S/N" }.take(40),
                    "telefono" to client.telefono.trim().take(40),
                    "email" to client.email.trim().take(150),
                    "direccion" to client.direccion.trim().take(250),
                    "tipoCliente" to tipo,
                    "honorariosGs" to client.honorariosGs.coerceAtLeast(0L),
                    "estadoCrm" to crm,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.update(updates).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, if (isUpdate) OperationType.UPDATE else OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteClient(clientId: String): Result<Unit> {
        return deleteDoc("clients", sanitizeId(clientId))
    }

    // --- Cases ---
    fun observeCases(): Flow<List<CaseEntity>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/cases"
        emitAll(
            db.collection("users").document(uid).collection("cases")
                .snapshots()
                .map { snapshot ->
                    snapshot.documents.mapNotNull { doc ->
                        val data = doc.getData(DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) ?: return@mapNotNull null
                        CaseEntity(
                            id = doc.id,
                            caseNumber = data["caseNumber"] as? String ?: "",
                            title = data["title"] as? String ?: "",
                            description = data["description"] as? String ?: "",
                            court = data["court"] as? String ?: "",
                            secretary = data["secretary"] as? String ?: "",
                            judge = data["judge"] as? String ?: "",
                            clientId = data["clientId"] as? String ?: "",
                            clientName = data["clientName"] as? String ?: "",
                            counterpartyName = data["counterpartyName"] as? String ?: "",
                            legalField = data["legalField"] as? String ?: "CIVIL_COMERCIAL",
                            status = data["status"] as? String ?: "ABIERTO",
                            isEncrypted = data["encrypted"] as? Boolean ?: true,
                            encryptionHash = data["encryptionHash"] as? String ?: "",
                            notes = data["notes"] as? String ?: "",
                            documentsCount = (data["documentsCount"] as? Number)?.toInt() ?: 0,
                            openedAt = doc.getTimestamp("createdAt", DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)?.toDate()?.time
                                ?: System.currentTimeMillis(),
                            lastUpdated = doc.getTimestamp("updatedAt", DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)?.toDate()?.time
                                ?: System.currentTimeMillis()
                        )
                    }
                }
                .catch { error ->
                    rethrowIfCancellationAndLog(error, OperationType.LIST, path, uid)
                    throw error
                }
        )
    }

    suspend fun createCase(caseEntity: CaseEntity): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/cases"
        return try {
            val uid = requireUserId()
            val cid = sanitizeId(caseEntity.id)
            val docRef = db.collection("users").document(uid).collection("cases").document(cid)
            docPath = docRef.path
            val payload = mapOf<String, Any?>(
                "userId" to uid,
                "caseNumber" to caseEntity.caseNumber.trim().ifBlank { "S/N" }.take(60),
                "title" to caseEntity.title.trim().ifBlank { "Expediente" }.take(250),
                "description" to caseEntity.description.trim().take(2000).ifBlank { null },
                "court" to caseEntity.court.trim().ifBlank { "Juzgado de Primera Instancia" }.take(200),
                "secretary" to caseEntity.secretary.trim().take(100).ifBlank { null },
                "judge" to caseEntity.judge.trim().take(150).ifBlank { null },
                "clientId" to caseEntity.clientId.trim().take(128).ifBlank { null },
                "clientName" to caseEntity.clientName.trim().ifBlank { "Cliente" }.take(150),
                "counterpartyName" to caseEntity.counterpartyName.trim().take(150).ifBlank { null },
                "legalField" to caseEntity.legalField.take(60),
                "status" to caseEntity.status.take(60),
                "encrypted" to caseEntity.isEncrypted,
                "encryptionHash" to validHash(caseEntity.encryptionHash),
                "notes" to caseEntity.notes.trim().take(5000).ifBlank { null },
                "documentsCount" to caseEntity.documentsCount.coerceIn(0, 10000),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateCase(caseEntity: CaseEntity): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/cases/${caseEntity.id}"
        return try {
            val uid = requireUserId()
            val cid = sanitizeId(caseEntity.id)
            val docRef = db.collection("users").document(uid).collection("cases").document(cid)
            docPath = docRef.path
            val updates = mapOf<String, Any>(
                "caseNumber" to caseEntity.caseNumber.trim().ifBlank { "S/N" }.take(60),
                "title" to caseEntity.title.trim().ifBlank { "Expediente" }.take(250),
                "description" to caseEntity.description.trim().take(2000),
                "court" to caseEntity.court.trim().ifBlank { "Juzgado" }.take(200),
                "secretary" to caseEntity.secretary.trim().take(100),
                "judge" to caseEntity.judge.trim().take(150),
                "clientId" to caseEntity.clientId.trim().take(128),
                "clientName" to caseEntity.clientName.trim().ifBlank { "Cliente" }.take(150),
                "counterpartyName" to caseEntity.counterpartyName.trim().take(150),
                "legalField" to caseEntity.legalField.take(60),
                "status" to caseEntity.status.take(60),
                "encrypted" to caseEntity.isEncrypted,
                "encryptionHash" to validHash(caseEntity.encryptionHash),
                "notes" to caseEntity.notes.trim().take(5000),
                "documentsCount" to caseEntity.documentsCount.coerceIn(0, 10000),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.update(updates).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteCase(caseId: String): Result<Unit> = deleteDoc("cases", sanitizeId(caseId))

    // --- Documents ---
    fun observeDocuments(): Flow<List<DocumentEntity>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/documents"
        emitAll(
            db.collection("users").document(uid).collection("documents")
                .snapshots()
                .map { snapshot ->
                    snapshot.documents.mapNotNull { doc ->
                        val data = doc.getData(DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) ?: return@mapNotNull null
                        DocumentEntity(
                            id = doc.id,
                            expedienteId = data["caseId"] as? String ?: "",
                            nombre = data["name"] as? String ?: "",
                            tipo = data["docType"] as? String ?: "TEXTO",
                            version = (data["version"] as? Number)?.toInt() ?: 1,
                            archivoUrl = data["filePath"] as? String ?: "",
                            contenido = data["content"] as? String ?: "",
                            estadoRevision = data["reviewStatus"] as? String ?: "BORRADOR_IA",
                            sha256Hash = data["sha256Hash"] as? String ?: "",
                            createdAt = doc.getTimestamp("createdAt", DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)?.toDate()?.time
                                ?: System.currentTimeMillis()
                        )
                    }
                }
                .catch { error ->
                    rethrowIfCancellationAndLog(error, OperationType.LIST, path, uid)
                    throw error
                }
        )
    }

    suspend fun saveDocument(doc: DocumentEntity, isUpdate: Boolean = false): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/documents"
        return try {
            val uid = requireUserId()
            val did = sanitizeId(doc.id)
            val docRef = db.collection("users").document(uid).collection("documents").document(did)
            docPath = docRef.path
            val status = if (doc.estadoRevision in setOf("BORRADOR_IA", "REVISADO_APROBADO", "ADJUNTO_ORIGINAL")) {
                doc.estadoRevision
            } else "BORRADOR_IA"

            if (!isUpdate) {
                val payload = mapOf<String, Any?>(
                    "userId" to uid,
                    "caseId" to sanitizeId(doc.expedienteId),
                    "name" to doc.nombre.trim().ifBlank { "Documento" }.take(200),
                    "docType" to doc.tipo.trim().ifBlank { "TEXTO" }.take(60),
                    "version" to doc.version.coerceIn(1, 1000),
                    "filePath" to doc.archivoUrl.take(500).ifBlank { null },
                    "content" to doc.contenido.take(50000).ifBlank { null },
                    "reviewStatus" to status,
                    "sha256Hash" to validHash(doc.sha256Hash),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                docRef.set(payload).await()
            } else {
                docRef.update(
                    mapOf(
                        "name" to doc.nombre.trim().ifBlank { "Documento" }.take(200),
                        "version" to doc.version.coerceIn(1, 1000),
                        "filePath" to doc.archivoUrl.take(500),
                        "content" to doc.contenido.take(50000),
                        "reviewStatus" to status,
                        "sha256Hash" to validHash(doc.sha256Hash),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, if (isUpdate) OperationType.UPDATE else OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteDocument(docId: String): Result<Unit> = deleteDoc("documents", sanitizeId(docId))

    // --- Conversations & Messages ---
    suspend fun saveConversationAndMessages(
        conversation: ConversationEntity,
        messages: List<MessageEntity>
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/conversations"
        return try {
            val uid = requireUserId()
            val cid = sanitizeId(conversation.id)
            val convRef = db.collection("users").document(uid).collection("conversations").document(cid)
            docPath = convRef.path
            val existingConv = convRef.get().await()
            if (!existingConv.exists()) {
                val convPayload = mapOf<String, Any?>(
                    "userId" to uid,
                    "caseId" to conversation.expedienteId.takeIf { it.isNotBlank() }?.let { sanitizeId(it) },
                    "title" to conversation.titulo.trim().ifBlank { "Consulta Jurídica" }.take(250),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                convRef.set(convPayload).await()
            } else {
                val convUpdates = mapOf<String, Any?>(
                    "caseId" to conversation.expedienteId.takeIf { it.isNotBlank() }?.let { sanitizeId(it) },
                    "title" to conversation.titulo.trim().ifBlank { "Consulta Jurídica" }.take(250),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                convRef.update(convUpdates).await()
            }

            for (msg in messages) {
                val mid = sanitizeId(msg.id)
                val msgRef = convRef.collection("messages").document(mid)
                if (!msgRef.get().await().exists()) {
                    val citations = msg.citasJoined.split("|").map { it.trim() }.filter { it.isNotBlank() }.take(20)
                    val msgPayload = mapOf<String, Any>(
                        "userId" to uid,
                        "role" to if (msg.rol == "user") "user" else "assistant",
                        "content" to msg.contenido.trim().ifBlank { "-" }.take(30000),
                        "citations" to citations,
                        "draft" to msg.esBorrador,
                        "createdAt" to FieldValue.serverTimestamp()
                    )
                    msgRef.set(msgPayload).await()
                }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    // --- Judicial Events / Deadlines ---
    fun observeEvents(): Flow<List<DeadlineEntity>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/events"
        emitAll(
            db.collection("users").document(uid).collection("events")
                .snapshots()
                .map { snapshot ->
                    snapshot.documents.mapNotNull { doc ->
                        val data = doc.getData(DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) ?: return@mapNotNull null
                        DeadlineEntity(
                            id = doc.id,
                            caseId = data["caseId"] as? String ?: "",
                            caseTitle = data["caseTitle"] as? String ?: "",
                            title = data["title"] as? String ?: "",
                            description = data["description"] as? String ?: "",
                            eventType = data["eventType"] as? String ?: "PLAZO_PROCESAL",
                            dueDateMillis = (data["dueDateMillis"] as? Number)?.toLong() ?: System.currentTimeMillis(),
                            businessDaysRemaining = (data["businessDaysRemaining"] as? Number)?.toInt() ?: 0,
                            isFatal = data["fatal"] as? Boolean ?: false,
                            isCompleted = data["completed"] as? Boolean ?: false,
                            reminderDaysBefore = (data["reminderDaysBefore"] as? Number)?.toInt() ?: 2,
                            alertSent = data["alertSent"] as? Boolean ?: false
                        )
                    }
                }
                .catch { error ->
                    rethrowIfCancellationAndLog(error, OperationType.LIST, path, uid)
                    throw error
                }
        )
    }

    suspend fun saveEvent(event: DeadlineEntity, isUpdate: Boolean = false): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/events"
        return try {
            val uid = requireUserId()
            val eid = sanitizeId(event.id)
            val docRef = db.collection("users").document(uid).collection("events").document(eid)
            docPath = docRef.path
            val safeType = if (event.eventType in setOf("AUDIENCIA", "PLAZO_PROCESAL", "ACTUACION", "VENCIMIENTO")) {
                event.eventType
            } else "PLAZO_PROCESAL"

            if (!isUpdate) {
                val payload = mapOf<String, Any?>(
                    "userId" to uid,
                    "caseId" to sanitizeId(event.caseId.ifBlank { "general" }),
                    "caseTitle" to event.caseTitle.trim().ifBlank { "Expediente General" }.take(250),
                    "title" to event.title.trim().ifBlank { "Actuación" }.take(250),
                    "description" to event.description.trim().take(2000).ifBlank { null },
                    "eventType" to safeType,
                    "dueDateMillis" to event.dueDateMillis,
                    "businessDaysRemaining" to event.businessDaysRemaining.coerceIn(-3650, 3650),
                    "fatal" to event.isFatal,
                    "completed" to event.isCompleted,
                    "reminderDaysBefore" to event.reminderDaysBefore.coerceIn(0, 90),
                    "alertSent" to event.alertSent,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                docRef.set(payload).await()
            } else {
                docRef.update(
                    mapOf(
                        "title" to event.title.trim().ifBlank { "Actuación" }.take(250),
                        "description" to event.description.trim().take(2000),
                        "eventType" to safeType,
                        "dueDateMillis" to event.dueDateMillis,
                        "businessDaysRemaining" to event.businessDaysRemaining.coerceIn(-3650, 3650),
                        "fatal" to event.isFatal,
                        "completed" to event.isCompleted,
                        "reminderDaysBefore" to event.reminderDaysBefore.coerceIn(0, 90),
                        "alertSent" to event.alertSent,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, if (isUpdate) OperationType.UPDATE else OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteEvent(eventId: String): Result<Unit> = deleteDoc("events", sanitizeId(eventId))

    // --- Contract Analyses & Findings ---
    suspend fun saveContractAnalysis(
        analysis: ContractAnalysisEntity,
        findings: List<ContractFindingEntity>
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/contract_analyses"
        return try {
            val uid = requireUserId()
            val aid = sanitizeId(analysis.id)
            val docRef = db.collection("users").document(uid).collection("contract_analyses").document(aid)
            docPath = docRef.path
            val risk = if (analysis.riesgoGeneral in setOf("ALTO", "MEDIO", "BAJO")) analysis.riesgoGeneral else "MEDIO"
            val payload = mapOf<String, Any?>(
                "userId" to uid,
                "documentId" to analysis.documentoId.takeIf { it.isNotBlank() }?.let { sanitizeId(it) },
                "documentName" to analysis.nombreDocumento.trim().ifBlank { "Contrato" }.take(250),
                "overallRisk" to risk,
                "summary" to analysis.resumen.trim().ifBlank { "Resumen" }.take(10000),
                "recommendations" to analysis.recomendaciones.trim().ifBlank { "Revisar" }.take(10000),
                "reviewedByLawyer" to analysis.revisadoPorAbogado,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }
            docRef.set(payload).await()

            for (f in findings) {
                val fid = sanitizeId(f.id)
                val fRef = docRef.collection("findings").document(fid)
                val fRisk = if (f.nivelRiesgo in setOf("ALTO", "MEDIO", "BAJO")) f.nivelRiesgo else "MEDIO"
                val fPayload = mapOf<String, Any?>(
                    "userId" to uid,
                    "findingType" to f.tipo.trim().ifBlank { "Hallazgo" }.take(120),
                    "riskLevel" to fRisk,
                    "clauseExcerpt" to f.clausulaFragmento.trim().take(3000).ifBlank { null },
                    "description" to f.descripcion.trim().ifBlank { "Detalle" }.take(5000),
                    "createdAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                fRef.set(fPayload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun markContractReviewed(analysisId: String, reviewed: Boolean, recommendations: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/contract_analyses/$analysisId"
        return try {
            val uid = requireUserId()
            val aid = sanitizeId(analysisId)
            val docRef = db.collection("users").document(uid).collection("contract_analyses").document(aid)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "reviewedByLawyer" to reviewed,
                    "recommendations" to recommendations.trim().ifBlank { "Revisado" }.take(10000),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    // --- Audit Logs ---
    suspend fun logAudit(log: AuditLogEntity): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/audit_logs"
        return try {
            val uid = requireUserId()
            val lid = sanitizeId(log.id)
            val docRef = db.collection("users").document(uid).collection("audit_logs").document(lid)
            docPath = docRef.path
            val payload = mapOf<String, Any>(
                "userId" to uid,
                "action" to log.accion.trim().ifBlank { "ACCION" }.take(120),
                "module" to log.modulo.trim().ifBlank { "SISTEMA" }.take(80),
                "detail" to log.detalle.trim().ifBlank { "-" }.take(1000),
                "createdAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    private suspend fun deleteDoc(collectionName: String, docId: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/$collectionName/$docId"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection(collectionName).document(docId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    private fun rethrowIfCancellationAndLog(
        error: Throwable,
        operationType: OperationType,
        path: String,
        uid: String
    ) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(exceptionToLog, operationType, path)
        }
    }
}
