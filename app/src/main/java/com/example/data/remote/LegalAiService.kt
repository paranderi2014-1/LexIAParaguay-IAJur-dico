package com.example.data.remote

import android.util.Log
import com.example.data.local.CaseEntity
import com.example.data.local.DocumentEntity
import com.example.data.local.JurisprudenciaEntity
import com.example.data.local.NormativaEntity
import com.example.data.model.AnalysisOption
import com.example.data.model.LegalQueryMode
import com.example.data.model.PendingChatAttachment
import com.example.data.model.StructuredLegalAnswer
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.InlineDataPart
import com.google.firebase.ai.type.PublicPreviewAPI
import com.google.firebase.ai.type.ResponseModality
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.SpeechConfig
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.Tool
import com.google.firebase.ai.type.Voice
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout
import org.json.JSONObject
import java.text.Normalizer
import kotlin.math.sqrt

private const val TAG = "LegalAiService"

data class RagMatch(
    val citationLabel: String,
    val sourceUrlOrOrg: String,
    val snippet: String,
    val fuero: String = "General",
    val score: Float = 0f
)

data class ContractFindingDraft(
    val findingType: String,
    val riskLevel: String, // ALTO, MEDIO, BAJO
    val clauseExcerpt: String,
    val description: String
)

data class ContractAnalysisOutput(
    val overallRisk: String, // ALTO, MEDIO, BAJO
    val summary: String,
    val recommendations: String,
    val findings: List<ContractFindingDraft>
)

sealed interface LegalStreamEvent {
    data class Chunk(
        val accumulatedText: String,
        val citations: List<String>,
        val thinkingText: String = "",
        val modelLabel: String = ""
    ) : LegalStreamEvent

    data class Completed(
        val finalText: String,
        val citations: List<String>,
        val isDraft: Boolean,
        val thinkingText: String = "",
        val modelLabel: String = ""
    ) : LegalStreamEvent

    data class Error(val message: String) : LegalStreamEvent
}

object LegalVectorMath {
    private const val DIMENSIONS = 128

    private val stopWords = setOf(
        "como", "para", "sobre", "entre", "desde", "hasta", "cual", "cuales",
        "donde", "cuando", "segun", "ante", "bajo", "contra", "esta", "este",
        "esto", "unos", "unas", "pero", "porque", "que", "del", "las", "los",
        "una", "uno", "con", "sin", "por", "ley", "art", "articulo"
    )

    fun normalizeText(input: String): String {
        val decomposed = Normalizer.normalize(input.lowercase(), Normalizer.Form.NFD)
        return decomposed.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
    }

    fun tokenize(input: String): List<String> {
        return normalizeText(input)
            .split(Regex("[^a-z0-9]+"))
            .filter { it.length >= 2 && it !in stopWords }
    }

    fun embed(text: String): FloatArray {
        val vec = FloatArray(DIMENSIONS)
        val tokens = tokenize(text)
        if (tokens.isEmpty()) return vec
        for (i in tokens.indices) {
            val token = tokens[i]
            addHashedFeature(vec, token, 1.5f)
            if (token.length >= 5) {
                for (j in 0..token.length - 3) {
                    addHashedFeature(vec, token.substring(j, j + 3), 0.45f)
                }
            }
            if (i + 1 < tokens.size) {
                addHashedFeature(vec, "${token}_${tokens[i + 1]}", 1.2f)
            }
        }
        var norm = 0f
        for (v in vec) norm += v * v
        val denom = sqrt(norm)
        if (denom > 1e-6f) {
            for (i in vec.indices) vec[i] /= denom
        }
        return vec
    }

    private fun addHashedFeature(vec: FloatArray, feature: String, weight: Float) {
        val h1 = feature.hashCode()
        val idx = (h1 and 0x7FFFFFFF) % DIMENSIONS
        val sign = if ((h1 ushr 31) == 0) 1f else -1f
        vec[idx] += sign * weight
    }

    fun cosineSimilarity(a: FloatArray, b: FloatArray): Float {
        val len = minOf(a.size, b.size)
        var dot = 0f
        for (i in 0 until len) dot += a[i] * b[i]
        return dot.coerceIn(-1f, 1f)
    }
}

object LegalRagEngine {

    fun retrieveContext(
        query: String,
        normativas: List<NormativaEntity>,
        jurisprudencias: List<JurisprudenciaEntity>,
        linkedCase: CaseEntity? = null
    ): List<RagMatch> {
        return retrieveHybridContext(
            query = query,
            normativas = normativas,
            jurisprudencias = jurisprudencias,
            caseDocuments = emptyList(),
            linkedCase = linkedCase,
            fueroFilter = "General"
        )
    }

    fun retrieveHybridContext(
        query: String,
        normativas: List<NormativaEntity>,
        jurisprudencias: List<JurisprudenciaEntity>,
        caseDocuments: List<DocumentEntity> = emptyList(),
        linkedCase: CaseEntity? = null,
        fueroFilter: String = "General",
        limit: Int = 6
    ): List<RagMatch> {
        val normalizedQuery = LegalVectorMath.normalizeText(query).trim()
        val queryVec = LegalVectorMath.embed(query)
        val queryTokens = LegalVectorMath.tokenize(query).toSet()

        val candidates = buildList {
            normativas.forEach { norm ->
                val searchable = LegalVectorMath.normalizeText(
                    "${norm.titulo} ${norm.tipo} ${norm.numero} ${norm.materia} ${norm.texto}"
                )
                val docVec = LegalVectorMath.embed(searchable)
                val cosine = LegalVectorMath.cosineSimilarity(queryVec, docVec).coerceAtLeast(0f)
                val overlap = if (queryTokens.isNotEmpty()) {
                    queryTokens.count { searchable.contains(it) }.toFloat() / queryTokens.size
                } else 0f
                val exactBoost = if (normalizedQuery.isNotBlank() &&
                    (searchable.contains(normalizedQuery) ||
                        queryTokens.any { it.length >= 3 && LegalVectorMath.normalizeText(norm.numero).contains(it) })
                ) 0.30f else 0f
                val fueroBoost = when {
                    linkedCase != null && norm.materia.equals(linkedCase.legalField, ignoreCase = true) -> 0.14f
                    fueroFilter != "General" && norm.materia.contains(fueroFilter.take(6), ignoreCase = true) -> 0.12f
                    else -> 0f
                }
                val score = (cosine * 0.55f + overlap * 0.30f + exactBoost + fueroBoost).coerceIn(0f, 1f)
                add(
                    RagMatch(
                        citationLabel = "${norm.numero} (${norm.tipo})",
                        sourceUrlOrOrg = norm.fuente,
                        snippet = "${norm.titulo}: ${norm.texto}",
                        fuero = norm.materia,
                        score = score
                    )
                )
            }

            jurisprudencias.forEach { jur ->
                val searchable = LegalVectorMath.normalizeText(
                    "${jur.tribunal} ${jur.numeroExpediente} ${jur.resumen} ${jur.texto}"
                )
                val docVec = LegalVectorMath.embed(searchable)
                val cosine = LegalVectorMath.cosineSimilarity(queryVec, docVec).coerceAtLeast(0f)
                val overlap = if (queryTokens.isNotEmpty()) {
                    queryTokens.count { searchable.contains(it) }.toFloat() / queryTokens.size
                } else 0f
                val exactBoost = if (normalizedQuery.isNotBlank() && searchable.contains(normalizedQuery)) 0.25f else 0f
                val score = (cosine * 0.55f + overlap * 0.30f + exactBoost).coerceIn(0f, 1f)
                add(
                    RagMatch(
                        citationLabel = "${jur.tribunal} - ${jur.resumen}",
                        sourceUrlOrOrg = jur.fuente,
                        snippet = jur.texto,
                        fuero = "Jurisprudencia",
                        score = score
                    )
                )
            }

            // Strict case isolation: only retrieve document excerpts belonging to the active linked case
            if (linkedCase != null) {
                caseDocuments
                    .filter { it.expedienteId == linkedCase.id && it.contenido.isNotBlank() }
                    .forEach { doc ->
                        val searchable = LegalVectorMath.normalizeText("${doc.nombre} ${doc.tipo} ${doc.contenido}")
                        val docVec = LegalVectorMath.embed(searchable)
                        val cosine = LegalVectorMath.cosineSimilarity(queryVec, docVec).coerceAtLeast(0f)
                        val overlap = if (queryTokens.isNotEmpty()) {
                            queryTokens.count { searchable.contains(it) }.toFloat() / queryTokens.size
                        } else 0f
                        val score = (cosine * 0.55f + overlap * 0.30f + 0.15f).coerceIn(0f, 1f)
                        add(
                            RagMatch(
                                citationLabel = "Doc. Expediente: ${doc.nombre} (v${doc.version})",
                                sourceUrlOrOrg = "Expediente ${linkedCase.caseNumber}",
                                snippet = doc.contenido.take(650),
                                fuero = linkedCase.legalField,
                                score = score
                            )
                        )
                    }
            }
        }

        val ranked = candidates
            .filter { it.score > 0.08f }
            .sortedByDescending { it.score }
            .take(limit)

        if (ranked.isNotEmpty()) return ranked

        return normativas.take(2).map { norm ->
            RagMatch(
                citationLabel = "${norm.numero} (${norm.tipo})",
                sourceUrlOrOrg = norm.fuente,
                snippet = "${norm.titulo}: ${norm.texto}",
                fuero = norm.materia,
                score = 0.2f
            )
        }
    }
}

@OptIn(PublicPreviewAPI::class)
class LegalAiService {

    companion object {
        private const val STREAM_TIMEOUT_MS = 60_000L
        const val MODEL_CHAT_DEFAULT = "gemini-3.8-flash"
        const val MODEL_FAST_QUERY = "gemini-3.5-flash-lite"
        const val MODEL_TTS = "gemini-3.1-flash-tts-preview"

        private val PARAGUAY_SYSTEM_PROMPT = """
            Eres LexiaPy, Asistente Jurídico Inteligente especializado exclusivamente en el derecho positivo, jurisprudencia y práctica forense de la República del Paraguay.
            Reglas obligatorias de rigor jurídico:
            1. Responde siempre en castellano claro, sobrio y estructurado (Base normativa -> Análisis jurídico y vigencia -> Citas y fuentes verificables).
            2. Prioriza como fuentes oficiales de verificación: Biblioteca y Archivo del Congreso Nacional (bacn.gov.py/leyes-paraguayas), Poder Judicial (pj.gov.py), Corte Suprema de Justicia (csj.gov.py/portal, csj.gov.py/gestion/, csj.gov.py/jurisprudencia/, csj.gov.py/legislacion/, apps.csj.gov.py).
            3. Cuando recibas fragmentos recuperados del RAG jurídico, documentos adjuntos o Memoria del Expediente activo, cítalos explícitamente indicando el cuerpo legal y el número de artículo.
            4. Nunca inventes números de leyes, artículos, expedientes ni Acuerdos y Sentencias. Si un dato requiere confirmación oficial adicional, decláralo expresamente.
            5. Al final incluye brevemente: "Aviso: La IA asiste y no reemplaza el criterio profesional del abogado."
        """.trimIndent()
    }

    private val chatModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_CHAT_DEFAULT,
            systemInstruction = content { text(PARAGUAY_SYSTEM_PROMPT) }
        )
    }

    private val searchGroundedModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_CHAT_DEFAULT,
            tools = listOf(Tool.googleSearch()),
            systemInstruction = content { text(PARAGUAY_SYSTEM_PROMPT) }
        )
    }

    private val highThinkingModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_CHAT_DEFAULT,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.HIGH
                }
            },
            systemInstruction = content { text(PARAGUAY_SYSTEM_PROMPT) }
        )
    }

    private val ttsModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_TTS,
            generationConfig = generationConfig {
                responseModalities = listOf(ResponseModality.AUDIO)
                speechConfig = SpeechConfig(voice = Voice("KORE"))
            }
        )
    }

    private val structuredAnswerSchema = Schema.obj(
        properties = mapOf(
            "titulo" to Schema.string(description = "Título jurídico breve de la consulta en castellano"),
            "resumenEjecutivo" to Schema.string(description = "Síntesis directa de la respuesta jurídica"),
            "normativaAplicable" to Schema.array(
                items = Schema.string(),
                description = "Lista de artículos, leyes y códigos paraguayos aplicables"
            ),
            "analisisJuridico" to Schema.string(description = "Desarrollo doctrinal, procesal y sistemático"),
            "fuentesOficiales" to Schema.array(
                items = Schema.string(),
                description = "Referencias oficiales de BACN, Poder Judicial o Corte Suprema de Justicia"
            ),
            "advertenciaAcademica" to Schema.string(description = "Nota de cautela profesional")
        ),
        optionalProperties = listOf("advertenciaAcademica")
    )

    private val structuredModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_CHAT_DEFAULT,
            generationConfig = generationConfig {
                temperature = 0.2f
                responseMimeType = "application/json"
                responseSchema = structuredAnswerSchema
            },
            systemInstruction = content { text(PARAGUAY_SYSTEM_PROMPT) }
        )
    }

    private val contractSchema = Schema.obj(
        properties = mapOf(
            "overallRisk" to Schema.enumeration(
                values = listOf("ALTO", "MEDIO", "BAJO"),
                description = "Nivel de riesgo jurídico general del contrato"
            ),
            "summary" to Schema.string(description = "Resumen ejecutivo del análisis contractual en español"),
            "recommendations" to Schema.string(description = "Recomendaciones concretas para revisión profesional"),
            "findings" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "findingType" to Schema.string(description = "Tipo de hallazgo (ej: Cláusula Abusiva, Omisión, Penalidad Desproporcionada, Jurisdicción, Protección de Datos)"),
                        "riskLevel" to Schema.enumeration(
                            values = listOf("ALTO", "MEDIO", "BAJO"),
                            description = "Nivel de riesgo del hallazgo"
                        ),
                        "clauseExcerpt" to Schema.string(description = "Fragmento literal o cláusula relevante del contrato"),
                        "description" to Schema.string(description = "Explicación jurídica basada en derecho paraguayo y sugerencia de corrección")
                    )
                ),
                description = "Lista de cláusulas riesgosas, inconsistencias u omisiones detectadas"
            )
        )
    )

    private val contractAnalysisModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_CHAT_DEFAULT,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = contractSchema
            }
        )
    }

    fun streamLegalConsultation(
        prompt: String,
        isProfessionalProfile: Boolean,
        normativas: List<NormativaEntity>,
        jurisprudencias: List<JurisprudenciaEntity>,
        linkedCase: CaseEntity? = null
    ): Flow<LegalStreamEvent> {
        val ragMatches = LegalRagEngine.retrieveContext(prompt, normativas, jurisprudencias, linkedCase)
        return streamAdvancedLegalConsultation(
            prompt = prompt,
            fuero = linkedCase?.legalField ?: "General",
            analysisOption = AnalysisOption.WEB_SEARCH,
            isProfessionalProfile = isProfessionalProfile,
            ragMatches = ragMatches,
            conversationHistory = emptyList(),
            linkedCase = linkedCase,
            attachment = null
        )
    }

    fun streamAdvancedLegalConsultation(
        prompt: String,
        fuero: String,
        analysisOption: AnalysisOption,
        isProfessionalProfile: Boolean,
        ragMatches: List<RagMatch>,
        conversationHistory: List<Pair<Boolean, String>>,
        linkedCase: CaseEntity? = null,
        attachment: PendingChatAttachment? = null
    ): Flow<LegalStreamEvent> = flow {
        val activeModel = when (analysisOption.queryMode) {
            LegalQueryMode.SEARCH_GROUNDING -> searchGroundedModel
            LegalQueryMode.HIGH_THINKING -> highThinkingModel
        }
        val modelLabel = "${analysisOption.queryMode.modelLabel} · ${analysisOption.label}"

        val ragContextText = ragMatches.take(6).joinToString("\n") { match ->
            "- [${match.citationLabel} | Fuente: ${match.sourceUrlOrOrg}]: ${match.snippet}"
        }

        val caseContext = if (linkedCase != null) {
            """
            EXPEDIENTE VINCULADO EN CONTEXTO:
            - N°: ${linkedCase.caseNumber}
            - Carátula: ${linkedCase.title}
            - Juzgado: ${linkedCase.court} (${linkedCase.secretary})
            - Materia: ${linkedCase.legalField} | Estado: ${linkedCase.status}
            - Partes: ${linkedCase.clientName} vs. ${linkedCase.counterpartyName}
            - Notas: ${linkedCase.notes}
            """.trimIndent()
        } else {
            "Sin expediente específico vinculado."
        }

        val roleInstruction = if (isProfessionalProfile) {
            "Responde con rigor técnico procesal para un ABOGADO paraguayo, citando artículos de la Constitución Nacional, Códigos vigentes (CPC, CC, CT, CNA, CP, CPP) y leyes especiales."
        } else {
            "Responde en castellano claro, accesible y práctico para un CIUDADANO en Paraguay, explicando sus derechos y pasos sin jerga compleja pero citando los artículos de respaldo."
        }

        val enrichedPrompt = buildString {
            appendLine(roleInstruction)
            appendLine("Fuero / Materia seleccionada: $fuero")
            appendLine("Modo de análisis (${analysisOption.label}): ${analysisOption.instruction}")
            appendLine()
            if (ragContextText.isNotBlank()) {
                appendLine("FUENTES RECUPERADAS (RAG JURÍDICO):")
                appendLine(ragContextText)
                appendLine()
            }
            appendLine(caseContext)
            if (attachment != null) {
                appendLine()
                appendLine("DOCUMENTO / ARCHIVO ADJUNTO (${attachment.name}):")
                if (!attachment.textContent.isNullOrBlank()) {
                    appendLine(attachment.textContent.take(16_000))
                }
            }
            appendLine()
            appendLine("CONSULTA DEL USUARIO:")
            appendLine(prompt)
        }

        val historyContents: List<Content> = conversationHistory
            .takeLast(8)
            .filter { it.second.isNotBlank() }
            .map { (isUser, msgText) ->
                content(if (isUser) "user" else "model") { text(msgText) }
            }

        val userTurnContent = content("user") {
            text(enrichedPrompt)
            attachment?.imageBitmap?.let { image(it) }
            if (attachment?.binaryBytes != null && !attachment.mimeType.isNullOrBlank()) {
                inlineData(attachment.binaryBytes, attachment.mimeType)
            }
        }

        val collectedCitations = linkedSetOf<String>()
        ragMatches.take(5).forEach { collectedCitations.add(it.citationLabel) }
        if (linkedCase != null) collectedCitations.add("Expediente ${linkedCase.caseNumber}")
        if (attachment != null) collectedCitations.add("Adjunto: ${attachment.name}")

        val isDraftRequest = analysisOption == AnalysisOption.DRAFT_PREP || prompt.lowercase().let {
            it.contains("borrador") || it.contains("redactar") || it.contains("escrito") || it.contains("demanda") || it.contains("modelo")
        }

        val accumulated = StringBuilder()
        val thinkingAccumulated = StringBuilder()
        try {
            val chat = activeModel.startChat(history = historyContents)
            withTimeout(STREAM_TIMEOUT_MS) {
                chat.sendMessageStream(userTurnContent).collect { chunk ->
                    val chunkText = chunk.text.orEmpty()
                    if (chunkText.isNotEmpty()) {
                        accumulated.append(chunkText)
                    }
                    chunk.candidates.firstOrNull()?.content?.parts?.forEach { part ->
                        try {
                            val isThoughtMethod = part::class.java.methods.firstOrNull {
                                it.name == "isThought" || it.name == "getThought"
                            }
                            val isThought = (isThoughtMethod?.invoke(part) as? Boolean) == true
                            if (isThought) {
                                val textMethod = part::class.java.methods.firstOrNull { it.name == "getText" }
                                val t = textMethod?.invoke(part) as? String
                                if (!t.isNullOrBlank()) thinkingAccumulated.append(t)
                            }
                        } catch (_: Exception) {
                        }
                    }
                    chunk.candidates.firstOrNull()?.groundingMetadata?.groundingChunks?.forEach { gChunk ->
                        gChunk.web?.let { web ->
                            val label = listOfNotNull(
                                web.title?.takeIf { it.isNotBlank() },
                                web.uri?.takeIf { it.isNotBlank() }
                            ).joinToString(" — ")
                            if (label.isNotBlank()) collectedCitations.add(label)
                        }
                    }
                    if (accumulated.isNotEmpty()) {
                        emit(
                            LegalStreamEvent.Chunk(
                                accumulatedText = accumulated.toString(),
                                citations = collectedCitations.toList(),
                                thinkingText = thinkingAccumulated.toString(),
                                modelLabel = modelLabel
                            )
                        )
                    }
                }
            }
            val finalOutput = accumulated.toString().trim()
            if (finalOutput.isBlank()) {
                emit(LegalStreamEvent.Error("El modelo de IA devolvió una respuesta vacía. Intente reformular su consulta."))
            } else {
                val withDisclaimer = if (finalOutput.contains("criterio profesional", ignoreCase = true)) {
                    finalOutput
                } else {
                    "$finalOutput\n\nAviso: La IA asiste y no reemplaza el criterio profesional del abogado."
                }
                emit(
                    LegalStreamEvent.Completed(
                        finalText = withDisclaimer,
                        citations = collectedCitations.toList(),
                        isDraft = isDraftRequest,
                        thinkingText = thinkingAccumulated.toString().trim(),
                        modelLabel = modelLabel
                    )
                )
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Legal AI generation timed out", e)
            emit(LegalStreamEvent.Error("La consulta excedió el tiempo máximo de 60 segundos. Verifique su conexión e intente nuevamente."))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Legal AI generation failed", e)
            emit(LegalStreamEvent.Error("Error al consultar Firebase AI Logic: ${e.localizedMessage ?: "Error de conexión o App Check"}"))
        }
    }

    suspend fun generateStructuredConsultation(
        prompt: String,
        fuero: String,
        analysisOption: AnalysisOption,
        isProfessionalProfile: Boolean,
        ragMatches: List<RagMatch>,
        linkedCase: CaseEntity? = null
    ): Result<StructuredLegalAnswer> {
        return try {
            val ragContextText = ragMatches.take(5).joinToString("\n") {
                "- [${it.citationLabel} | ${it.sourceUrlOrOrg}]: ${it.snippet}"
            }
            val fullPrompt = buildString {
                appendLine("Emite un Dictamen Jurídico Estructurado en JSON estricto bajo legislación de Paraguay.")
                appendLine("Perfil destinatario: ${if (isProfessionalProfile) "Abogado litigante" else "Ciudadano (lenguaje claro)"} | Fuero: $fuero | Enfoque: ${analysisOption.label}")
                if (linkedCase != null) {
                    appendLine("Expediente: ${linkedCase.caseNumber} - ${linkedCase.title} (${linkedCase.court})")
                }
                if (ragContextText.isNotBlank()) {
                    appendLine("Fuentes RAG:\n$ragContextText")
                }
                appendLine("Consulta:\n$prompt")
            }

            val response = withTimeout(STREAM_TIMEOUT_MS) {
                structuredModel.generateContent(fullPrompt)
            }
            val rawJson = response.text ?: return Result.failure(IllegalStateException("Dictamen vacío."))
            Result.success(parseStructuredAnswerJson(rawJson))
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Structured consultation timed out", e)
            Result.failure(IllegalStateException("El dictamen estructurado excedió los 60 segundos."))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Structured consultation failed", e)
            Result.failure(e)
        }
    }

    fun parseStructuredAnswerJson(rawJson: String): StructuredLegalAnswer {
        val json = JSONObject(rawJson)
        val normArr = json.optJSONArray("normativaAplicable")
        val normas = buildList {
            if (normArr != null) {
                for (i in 0 until normArr.length()) {
                    normArr.optString(i).takeIf { it.isNotBlank() }?.let(::add)
                }
            }
        }
        val fuentesArr = json.optJSONArray("fuentesOficiales")
        val fuentes = buildList {
            if (fuentesArr != null) {
                for (i in 0 until fuentesArr.length()) {
                    fuentesArr.optString(i).takeIf { it.isNotBlank() }?.let(::add)
                }
            }
        }
        return StructuredLegalAnswer(
            titulo = json.optString("titulo", "Dictamen Jurídico Paraguayo"),
            resumenEjecutivo = json.optString("resumenEjecutivo", ""),
            normativaAplicable = normas,
            analisisJuridico = json.optString("analisisJuridico", ""),
            fuentesOficiales = fuentes,
            advertenciaAcademica = json.optString(
                "advertenciaAcademica",
                "Aviso: La IA asiste y no reemplaza el criterio profesional del abogado."
            )
        )
    }

    suspend fun synthesizeSpeech(text: String): Result<GeneratedAudioPayload> {
        return try {
            val clipped = text.trim().take(1800)
            if (clipped.isEmpty()) {
                return Result.failure(IllegalArgumentException("No hay texto para sintetizar."))
            }
            val payload = withTimeout(STREAM_TIMEOUT_MS) {
                val response = ttsModel.generateContent(
                    "Lee en voz alta con tono jurídico claro y pausado en español paraguayo el siguiente texto:\n\n$clipped"
                )
                val audioPart = response.candidates.firstOrNull()?.content?.parts
                    ?.filterIsInstance<InlineDataPart>()
                    ?.firstOrNull { it.mimeType.contains("audio", ignoreCase = true) }
                    ?: throw IllegalStateException("El modelo TTS ($MODEL_TTS) no devolvió audio compatible.")
                GeneratedAudioPayload(
                    bytes = audioPart.inlineData,
                    mimeType = audioPart.mimeType
                )
            }
            Result.success(payload)
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "TTS timed out", e)
            Result.failure(IllegalStateException("La síntesis de voz excedió los 60 segundos."))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "TTS synthesis failed", e)
            Result.failure(e)
        }
    }

    suspend fun refineDocumentWithAi(
        templateName: String,
        draftBody: String,
        linkedCase: CaseEntity?
    ): Result<String> {
        return try {
            val prompt = """
Eres LexiaPy, redactor jurídico especialista en práctica forense de la República del Paraguay.
Revisa y mejora la redacción formal del siguiente borrador "$templateName" sin inventar hechos nuevos ni reemplazar datos ya completados. Mantén las etiquetas {{...}} si faltan completar.
${if (linkedCase != null) "Contexto expediente: ${linkedCase.caseNumber} - ${linkedCase.title} (${linkedCase.court})" else ""}

BORRADOR BASE:
$draftBody

Devuelve únicamente el texto del documento jurídico listo para revisión del abogado.
            """.trimIndent()

            val response = withTimeout(STREAM_TIMEOUT_MS) {
                chatModel.generateContent(prompt)
            }
            val text = response.text?.trim()
            if (text.isNullOrBlank()) {
                Result.failure(IllegalStateException("El modelo devolvió un borrador vacío."))
            } else {
                Result.success(text)
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Document refinement timed out", e)
            Result.failure(IllegalStateException("La generación documental excedió los 60 segundos."))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Document refinement failed", e)
            Result.failure(e)
        }
    }

    suspend fun analyzeContract(
        documentName: String,
        contractText: String
    ): Result<ContractAnalysisOutput> {
        return try {
            if (contractText.isBlank()) {
                return Result.failure(IllegalArgumentException("El contrato no contiene texto legible para analizar."))
            }
            val prompt = """
Analiza el siguiente contrato bajo la legislación civil, comercial, laboral y de protección de datos vigente en la República del Paraguay (Código Civil Ley 1183/85, Ley 6534/2020, Ley 1334/98 Defensa del Consumidor si aplica).
Identifica cláusulas riesgosas, abusivas, ambigüedades, omisiones esenciales (jurisdicción, vigencia, penalidades, protección de datos) y emite recomendaciones claras para revisión del abogado.

NOMBRE DEL DOCUMENTO: $documentName
CONTENIDO DEL CONTRATO:
${contractText.take(28_000)}
            """.trimIndent()

            val response = withTimeout(STREAM_TIMEOUT_MS) {
                contractAnalysisModel.generateContent(prompt)
            }
            val rawJson = response.text
                ?: return Result.failure(IllegalStateException("El analizador devolvió una respuesta vacía."))

            val json = JSONObject(rawJson)
            val overallRisk = json.optString("overallRisk", "MEDIO").uppercase().let {
                if (it in setOf("ALTO", "MEDIO", "BAJO")) it else "MEDIO"
            }
            val summary = json.optString("summary", "Análisis generado para revisión profesional.")
            val recommendations = json.optString("recommendations", "Revisar cláusulas observadas antes de la firma.")
            val findingsArray = json.optJSONArray("findings")
            val findings = buildList {
                if (findingsArray != null) {
                    for (i in 0 until findingsArray.length()) {
                        val obj = findingsArray.optJSONObject(i) ?: continue
                        val risk = obj.optString("riskLevel", "MEDIO").uppercase().let {
                            if (it in setOf("ALTO", "MEDIO", "BAJO")) it else "MEDIO"
                        }
                        add(
                            ContractFindingDraft(
                                findingType = obj.optString("findingType", "Observación contractual").take(120),
                                riskLevel = risk,
                                clauseExcerpt = obj.optString("clauseExcerpt", "").take(2500),
                                description = obj.optString("description", "").take(4500)
                            )
                        )
                    }
                }
            }

            Result.success(
                ContractAnalysisOutput(
                    overallRisk = overallRisk,
                    summary = summary,
                    recommendations = recommendations,
                    findings = findings
                )
            )
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Contract analysis timed out", e)
            Result.failure(IllegalStateException("El análisis contractual excedió los 60 segundos."))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Contract analysis failed", e)
            Result.failure(e)
        }
    }
}
