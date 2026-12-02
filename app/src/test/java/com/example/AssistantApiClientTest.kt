package com.example

import com.example.data.remote.AssistantApiClient
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AssistantApiClientTest {

    private val client = AssistantApiClient(baseUrl = "https://assistant.example")

    @Test
    fun parseaLaRespuestaDelAsistente() {
        val raw = """
            {
              "text": "El plazo para contestar la demanda ordinaria es de 18 días hábiles.",
              "citations": ["Art. 396 C.P.C."],
              "suggestedFollowUps": ["¿Qué pasa si vence el plazo?"],
              "isDraftTemplate": false
            }
        """.trimIndent()

        val answer = client.parseAnswer(raw)

        assertEquals(
            "El plazo para contestar la demanda ordinaria es de 18 días hábiles.",
            answer?.text
        )
        assertEquals(listOf("Art. 396 C.P.C."), answer?.citations)
        assertEquals(listOf("¿Qué pasa si vence el plazo?"), answer?.suggestedFollowUps)
        assertFalse(answer?.isDraftTemplate ?: true)
    }

    @Test
    fun marcaLosBorradoresDeEscrito() {
        val raw = """
            {
              "text": "SEÑOR JUEZ: ...",
              "citations": [],
              "suggestedFollowUps": [],
              "isDraftTemplate": true
            }
        """.trimIndent()

        assertTrue(client.parseAnswer(raw)?.isDraftTemplate ?: false)
    }

    @Test
    fun descartaRespuestasSinTexto() {
        assertNull(client.parseAnswer("""{"citations":["Art. 1"]}"""))
        assertNull(client.parseAnswer("no es json"))
    }

    @Test
    fun leeElMensajeDeErrorDelBackend() {
        val raw = """{"error":{"code":"provider_error","message":"No se pudo obtener respuesta de Gemini."}}"""

        assertEquals(
            "No se pudo obtener respuesta de Gemini.",
            client.parseErrorMessage(raw)
        )
        assertNull(client.parseErrorMessage("<html>502</html>"))
    }
}
