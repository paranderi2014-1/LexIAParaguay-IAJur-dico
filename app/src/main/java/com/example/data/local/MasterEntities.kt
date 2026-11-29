package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// 1. usuarios
@Entity(tableName = "usuarios")
data class UserEntity(
    @PrimaryKey val id: String,
    val nombre: String,
    val apellido: String,
    val email: String,
    val rol: String,
    val estado: String = "ACTIVO",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

// 2. clientes
@Entity(tableName = "clientes")
data class ClientEntity(
    @PrimaryKey val id: String,
    val nombre: String,
    val apellido: String,
    val documento: String,
    val telefono: String,
    val email: String,
    val direccion: String,
    val tipoCliente: String = "PERSONA_FISICA",
    val honorariosGs: Long = 0L,
    val estadoCrm: String = "ACTIVO",
    val createdAt: Long = System.currentTimeMillis()
)

// 3. documentos (con versionado y estado de revisión profesional)
@Entity(tableName = "documentos")
data class DocumentEntity(
    @PrimaryKey val id: String,
    val expedienteId: String,
    val nombre: String,
    val tipo: String,
    val version: Int = 1,
    val archivoUrl: String = "",
    val contenido: String = "",
    val estadoRevision: String = "BORRADOR_IA",
    val sha256Hash: String = "",
    val parentDocId: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

// 4. plantillas
@Entity(tableName = "plantillas")
data class TemplateEntity(
    @PrimaryKey val id: String,
    val nombre: String,
    val tipo: String,
    val variablesCsv: String,
    val contenidoTemplate: String,
    val createdAt: Long = System.currentTimeMillis()
)

// 5. conversaciones
@Entity(tableName = "conversaciones")
data class ConversationEntity(
    @PrimaryKey val id: String,
    val expedienteId: String,
    val usuarioId: String,
    val titulo: String,
    val createdAt: Long = System.currentTimeMillis()
)

// 6. mensajes
@Entity(tableName = "mensajes")
data class MessageEntity(
    @PrimaryKey val id: String,
    val conversacionId: String,
    val rol: String,
    val contenido: String,
    val citasJoined: String = "",
    val esBorrador: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

// 7. normativas
@Entity(tableName = "normativas")
data class NormativaEntity(
    @PrimaryKey val id: String,
    val titulo: String,
    val tipo: String,
    val numero: String,
    val fecha: String,
    val materia: String,
    val texto: String,
    val fuente: String
)

// 8. jurisprudencias
@Entity(tableName = "jurisprudencias")
data class JurisprudenciaEntity(
    @PrimaryKey val id: String,
    val normativaId: String,
    val tribunal: String,
    val numeroExpediente: String,
    val fecha: String,
    val resumen: String,
    val texto: String,
    val fuente: String
)

// 9. alertas
@Entity(tableName = "alertas")
data class AlertEntity(
    @PrimaryKey val id: String,
    val eventoId: String,
    val usuarioId: String,
    val diasAntes: Int,
    val enviada: Boolean,
    val sentAt: Long = System.currentTimeMillis(),
    val mensaje: String = ""
)

// 10. analisis_contratos
@Entity(tableName = "analisis_contratos")
data class ContractAnalysisEntity(
    @PrimaryKey val id: String,
    val documentoId: String,
    val nombreDocumento: String,
    val riesgoGeneral: String,
    val resumen: String,
    val recomendaciones: String,
    val revisadoPorAbogado: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

// 11. hallazgos
@Entity(tableName = "hallazgos")
data class ContractFindingEntity(
    @PrimaryKey val id: String,
    val analisisId: String,
    val tipo: String,
    val nivelRiesgo: String,
    val clausulaFragmento: String,
    val descripcion: String
)

// 12. auditoria (registro persistente de acciones relevantes)
@Entity(tableName = "auditoria")
data class AuditLogEntity(
    @PrimaryKey val id: String,
    val usuarioId: String,
    val accion: String,
    val modulo: String,
    val detalle: String,
    val createdAt: Long = System.currentTimeMillis()
)
