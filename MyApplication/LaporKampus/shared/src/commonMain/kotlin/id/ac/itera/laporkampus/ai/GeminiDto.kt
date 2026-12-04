package id.ac.itera.laporkampus.ai

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject

const val GEMINI_MODEL = "gemini-2.5-flash"

@Serializable
data class GeminiPart(val text: String? = null)

@Serializable
data class GeminiContent(val parts: List<GeminiPart> = emptyList())

@Serializable
data class GeminiRequest(
    val contents: List<GeminiContent>,
    val generationConfig: GeminiGenerationConfig? = null
)

@Serializable
data class GeminiGenerationConfig(
    val responseMimeType: String = "application/json",
    val responseSchema: JsonObject? = null
)

@Serializable
data class GeminiCandidate(val content: GeminiContent? = null)

@Serializable
data class GeminiResponse(val candidates: List<GeminiCandidate>? = null)

fun skemaSaran(): JsonObject = buildJsonObject {
    put("type", "OBJECT")
    putJsonObject("properties") {
        putJsonObject("judulRingkas") { put("type", "STRING") }
        putJsonObject("kategori") { put("type", "STRING") }
        putJsonObject("gedung") { put("type", "STRING") }
        putJsonObject("urgensi") { put("type", "STRING") }
    }
    putJsonArray("required") {
        add(kotlinx.serialization.json.JsonPrimitive("judulRingkas"))
        add(kotlinx.serialization.json.JsonPrimitive("kategori"))
        add(kotlinx.serialization.json.JsonPrimitive("gedung"))
        add(kotlinx.serialization.json.JsonPrimitive("urgensi"))
    }
}

fun permintaan(prompt: String): GeminiRequest = GeminiRequest(
    contents = listOf(GeminiContent(parts = listOf(GeminiPart(text = prompt)))),
    generationConfig = GeminiGenerationConfig(
        responseMimeType = "application/json",
        responseSchema = skemaSaran()
    )
)
