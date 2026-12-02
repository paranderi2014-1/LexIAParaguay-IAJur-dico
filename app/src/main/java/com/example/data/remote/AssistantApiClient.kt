package com.example.data.remote

import com.example.BuildConfig
import com.example.data.model.UserProfile
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException
import java.util.concurrent.TimeUnit

/** Respuesta del asistente tal como la devuelve el backend (que consulta Gemini). */
@JsonClass(generateAdapter = false)
data class AssistantAnswer(
    val text: String = "",
    val citations: List<String> = emptyList(),
    val suggestedFollowUps: List<String> = emptyList(),
    val isDraftTemplate: Boolean = false
)

@JsonClass(generateAdapter = false)
private data class AssistantRequest(
    val prompt: String,
    val profile: String
)

@JsonClass(generateAdapter = false)
private data class AssistantErrorDetail(
    val code: String? = null,
    val message: String? = null
)

@JsonClass(generateAdapter = false)
private data class AssistantErrorBody(
    val error: AssistantErrorDetail? = null
)

/** Error con mensaje ya listo para mostrarse al usuario. */
class AssistantException(
    message: String,
    val retryable: Boolean = true
) : Exception(message)

/**
 * Cliente del backend propio del asistente. La clave de Gemini vive en el
 * servidor: la app solo conoce la URL del backend (BuildConfig).
 */
class AssistantApiClient(
    private val baseUrl: String = BuildConfig.ASSISTANT_BACKEND_URL,
    private val httpClient: OkHttpClient = defaultHttpClient()
) {

    private val moshi: Moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
    private val requestAdapter = moshi.adapter(AssistantRequest::class.java)
    private val answerAdapter = moshi.adapter(AssistantAnswer::class.java)
    private val errorAdapter = moshi.adapter(AssistantErrorBody::class.java)

    suspend fun ask(prompt: String, profile: UserProfile): Result<AssistantAnswer> =
        withContext(Dispatchers.IO) {
            val endpoint = chatEndpoint()
                ?: return@withContext Result.failure(
                    AssistantException(
                        "El asistente no tiene configurado el servidor (ASSISTANT_BACKEND_URL).",
                        retryable = false
                    )
                )

            val payload = requestAdapter.toJson(
                AssistantRequest(prompt = prompt, profile = profile.name)
            )
            val request = Request.Builder()
                .url(endpoint)
                .post(payload.toRequestBody(JSON_MEDIA_TYPE))
                .header("Accept", "application/json")
                .build()

            try {
                httpClient.newCall(request).execute().use { response ->
                    val raw = response.body?.string().orEmpty()
                    if (!response.isSuccessful) {
                        val message = parseErrorMessage(raw)
                            ?: "El servidor del asistente respondió con un error (${response.code})."
                        return@use Result.failure(
                            AssistantException(
                                message,
                                retryable = response.code >= 500 || response.code == 429
                            )
                        )
                    }
                    val answer = parseAnswer(raw)
                    if (answer == null) {
                        Result.failure(
                            AssistantException("La respuesta del asistente no se pudo interpretar.")
                        )
                    } else {
                        Result.success(answer)
                    }
                }
            } catch (e: IOException) {
                Result.failure(
                    AssistantException(
                        "No se pudo conectar con el servidor del asistente. Revisá tu conexión e intentá de nuevo."
                    )
                )
            }
        }

    private fun chatEndpoint(): String? {
        val base = baseUrl.trim().trimEnd('/')
        return if (base.isEmpty()) null else "$base/api/assistant/chat"
    }

    internal fun parseAnswer(raw: String): AssistantAnswer? =
        runCatching { answerAdapter.fromJson(raw) }
            .getOrNull()
            ?.takeIf { it.text.isNotBlank() }

    internal fun parseErrorMessage(raw: String): String? =
        runCatching { errorAdapter.fromJson(raw) }
            .getOrNull()
            ?.error
            ?.message
            ?.takeIf { it.isNotBlank() }

    private companion object {
        val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()

        fun defaultHttpClient(): OkHttpClient = OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }
}
