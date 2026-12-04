package id.ac.itera.pam.rafly.p9

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

interface AiRepository {
    suspend fun tanya(prompt: String): Result<String>
}

object PromptBuilder {
    fun formatKampusPrompt(pertanyaan: String): String =
        "Peran: Asisten Akademik ITERA.\n" +
            "Tugas: Jawab ringkas dan faktual untuk mahasiswa Teknik Informatika ITERA.\n" +
            "Pertanyaan Mahasiswa: $pertanyaan"
}

class SmartFallbackAiRepository : AiRepository {
    override suspend fun tanya(prompt: String): Result<String> = Result.success(
        when {
            "kmp" in prompt.lowercase() -> "Kotlin Multiplatform memungkinkan berbagi business logic & Compose UI di Android, iOS, dan Desktop."
            "jadwal" in prompt.lowercase() -> "Silakan cek SIAKAD ITERA untuk jadwal kuliah dan praktikum terbaru."
            else -> "Ringkasan AI: Pertanyaan kamu ('$prompt') telah diproses oleh Asisten ITERA."
        }
    )
}

@Serializable
private data class GeminiPart(val text: String)

@Serializable
private data class GeminiContent(val parts: List<GeminiPart>)

@Serializable
private data class GeminiReq(val contents: List<GeminiContent>)

@Serializable
private data class GeminiCandidate(val content: GeminiContent? = null)

@Serializable
private data class GeminiResp(val candidates: List<GeminiCandidate>? = null)

class RealAiRepository(
    private val apiKey: String = "",
    private val client: HttpClient = HttpClient {
        expectSuccess = true
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    },
    private val fallback: AiRepository = SmartFallbackAiRepository()
) : AiRepository {
    override suspend fun tanya(prompt: String): Result<String> {
        if (apiKey.isBlank()) return fallback.tanya(prompt)
        return runCatching {
            val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent"
            val resp: GeminiResp = client.post(url) {
                header("x-goog-api-key", apiKey)
                contentType(ContentType.Application.Json)
                setBody(GeminiReq(listOf(GeminiContent(listOf(GeminiPart(prompt))))))
            }.body()
            resp.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                ?: error("Respons Gemini kosong")
        }
    }
}
