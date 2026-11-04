package com.example.data.model

enum class UserProfile(val label: String, val subtitle: String) {
    ABOGADO("Perfil Abogado", "Herramientas procesales, expedientes y citas técnicas"),
    CIUDADANO("Perfil Ciudadano", "Derechos cotidianos, trámites claros y liquidaciones")
}

enum class LegalField(val displayName: String) {
    CIVIL_COMERCIAL("Civil y Comercial"),
    PENAL("Penal"),
    LABORAL("Laboral"),
    NINEZ_ADOLESCENCIA("Niñez y Adolescencia"),
    CONSTITUCIONAL("Constitucional"),
    CONTENCIOSO_ADMINISTRATIVO("Contencioso Admin.")
}

enum class CaseStatus(val label: String, val colorHex: Long) {
    EN_TRAMITE("En Trámite", 0xFFF59E0B),
    AUTOS_PARA_SENTENCIA("Autos p/ Sentencia", 0xFF3B82F6),
    APELACION("En Apelación", 0xFF8B5CF6),
    PLAZO_URGENTE("Plazo Urgente", 0xFFEF4444),
    CONCLUIDO("Concluido", 0xFF10B981)
}

data class LawArticle(
    val id: String,
    val codeName: String,
    val articleNumber: String,
    val title: String,
    val field: LegalField,
    val content: String,
    val jurisprudenceQuote: String? = null
)

data class CaseDocument(
    val id: String,
    val name: String,
    val fileType: String,
    val dateAdded: String,
    val sizeBytes: Long,
    val sha256Checksum: String,
    val isEncryptedAES: Boolean = true
)

data class ChatMessage(
    val id: String,
    val isFromUser: Boolean,
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val citations: List<String> = emptyList(),
    val isDraftTemplate: Boolean = false,
    val suggestedFollowUps: List<String> = emptyList()
)
