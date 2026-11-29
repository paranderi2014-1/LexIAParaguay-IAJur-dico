package com.example.data.model

import android.graphics.Bitmap

enum class UserProfile(val label: String, val subtitle: String) {
    ABOGADO("Perfil Abogado", "Herramientas procesales, expedientes y citas técnicas"),
    CIUDADANO("Perfil Ciudadano", "Derechos cotidianos, trámites claros y liquidaciones")
}

enum class PlatformRole(val label: String, val permissionsSummary: String) {
    ADMINISTRADOR("Administrador", "Configuración total y auditoría"),
    SOCIO("Socio", "Control estratégico y BI"),
    ABOGADO("Abogado", "Gestión completa de casos, documentos y análisis"),
    ASISTENTE("Asistente", "Operaciones diarias, agenda y carga documental"),
    CLIENTE("Cliente", "Portal de seguimiento en solo lectura")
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
    ABIERTO("Abierto", 0xFF0EA5E9),
    EN_TRAMITE("En Trámite", 0xFFF59E0B),
    AUTOS_PARA_SENTENCIA("Autos p/ Sentencia", 0xFF3B82F6),
    APELACION("En Apelación", 0xFF8B5CF6),
    PLAZO_URGENTE("Plazo Urgente", 0xFFEF4444),
    CONCLUIDO("Concluido", 0xFF10B981)
}

enum class DocumentReviewStatus(val label: String) {
    BORRADOR_IA("Borrador generado por IA"),
    REVISADO_APROBADO("Revisado / Aprobado por Profesional"),
    ADJUNTO_ORIGINAL("Documento Adjunto Original")
}

enum class JudicialEventType(val label: String) {
    AUDIENCIA("Audiencia"),
    PLAZO_PROCESAL("Plazo Procesal"),
    ACTUACION("Actuación Judicial"),
    VENCIMIENTO("Vencimiento")
}

enum class RiskLevel(val label: String, val colorHex: Long) {
    ALTO("Alto", 0xFFEF4444),
    MEDIO("Medio", 0xFFF59E0B),
    BAJO("Bajo", 0xFF10B981)
}

enum class ClientType(val label: String) {
    PERSONA_FISICA("Persona Física"),
    PERSONA_JURIDICA("Persona Jurídica")
}

enum class CrmStatus(val label: String) {
    PROSPECTO("Prospecto"),
    COTIZADO("Cotizado"),
    ACTIVO("Activo"),
    CERRADO("Cerrado")
}

enum class LegalQueryMode(val label: String, val modelLabel: String) {
    SEARCH_GROUNDING("Verificación Web", "Gemini 3.8 Flash · Grounding"),
    HIGH_THINKING("Razonamiento Profundo", "Gemini 3.8 Flash · Análisis")
}

enum class AnalysisOption(
    val label: String,
    val description: String,
    val instruction: String,
    val queryMode: LegalQueryMode
) {
    WEB_SEARCH(
        label = "Búsqueda web",
        description = "Verifica leyes y jurisprudencia en fuentes oficiales CSJ/BACN",
        instruction = "Prioriza la verificación con fuentes web oficiales paraguayas (BACN, PJ, CSJ).",
        queryMode = LegalQueryMode.SEARCH_GROUNDING
    ),
    EXPLAIN(
        label = "Explicar",
        description = "Explica conceptos jurídicos de forma clara, didáctica y con ejemplos",
        instruction = "Explica de forma didáctica, clara y paso a paso, con ejemplos prácticos aplicados al derecho paraguayo.",
        queryMode = LegalQueryMode.SEARCH_GROUNDING
    ),
    DEEP_RESEARCH(
        label = "Investigación profunda",
        description = "Análisis doctrinal y procesal exhaustivo con razonamiento avanzado",
        instruction = "Realiza una investigación jurídica profunda, sistemática y exhaustiva con doctrina, artículos concordantes y análisis procesal.",
        queryMode = LegalQueryMode.HIGH_THINKING
    ),
    CONTRACT_REVIEW(
        label = "Analizar contrato",
        description = "Detecta cláusulas riesgosas, omisiones y riesgos bajo el Código Civil",
        instruction = "Analiza cláusula por cláusula señalando riesgos (CRÍTICO/ALTO/MEDIO/BAJO), desequilibrios y mejoras de redacción bajo derecho paraguayo.",
        queryMode = LegalQueryMode.HIGH_THINKING
    ),
    DRAFT_PREP(
        label = "Estructurar escrito",
        description = "Genera esquema forense con citas y requisitos del CPC/CPT/CPP",
        instruction = "Estructura un borrador procesal paraguayo completo con Objeto, Hechos, Derecho, Pruebas y Petitorio, marcando entre corchetes los datos a completar.",
        queryMode = LegalQueryMode.SEARCH_GROUNDING
    ),
    CASE_SUMMARY(
        label = "Resumir expediente",
        description = "Extrae partes, plazos, pretensiones y riesgos del texto o caso",
        instruction = "Resume ejecutivamente hechos, partes, montos, plazos críticos, pretensiones, defensas y riesgos procesales en derecho paraguayo.",
        queryMode = LegalQueryMode.SEARCH_GROUNDING
    )
}

data class StructuredLegalAnswer(
    val titulo: String,
    val resumenEjecutivo: String,
    val normativaAplicable: List<String>,
    val analisisJuridico: String,
    val fuentesOficiales: List<String>,
    val advertenciaAcademica: String
)

data class PendingChatAttachment(
    val name: String,
    val textContent: String? = null,
    val imageBitmap: Bitmap? = null,
    val binaryBytes: ByteArray? = null,
    val mimeType: String? = null
)

data class TtsPlaybackState(
    val activeMessageId: String? = null,
    val isLoading: Boolean = false,
    val isPlaying: Boolean = false
)

data class LawArticle(
    val id: String,
    val codeName: String,
    val articleNumber: String,
    val title: String,
    val field: LegalField,
    val content: String,
    val jurisprudenceQuote: String? = null,
    val source: String = "BACN / CSJ Paraguay"
)

data class ChatMessage(
    val id: String,
    val isFromUser: Boolean,
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val citations: List<String> = emptyList(),
    val isDraftTemplate: Boolean = false,
    val suggestedFollowUps: List<String> = emptyList(),
    val isError: Boolean = false,
    val fuero: String = "General",
    val analysisMode: String = "",
    val modelUsed: String = "",
    val thinkingSummary: String? = null,
    val attachmentName: String? = null,
    val isStructured: Boolean = false,
    val structuredAnswer: StructuredLegalAnswer? = null
)
