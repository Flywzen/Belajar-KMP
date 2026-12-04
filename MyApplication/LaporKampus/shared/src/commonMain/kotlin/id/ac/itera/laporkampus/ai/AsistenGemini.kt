package id.ac.itera.laporkampus.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.Json

const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"
const val URL_GEMINI = "$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent"

fun buatClientGemini(): HttpClient = HttpClient {
    expectSuccess = true
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 15_000
    }
}

class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String
) : AsistenLaporan {
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        if (kunci.isBlank()) {
            return Result.success(analisisLokal(isi))
        }
        return try {
            val jawab: GeminiResponse = client.post(URL_GEMINI) {
                header("x-goog-api-key", kunci)
                contentType(ContentType.Application.Json)
                setBody(permintaan(susunPrompt(isi)))
            }.body()
            val teks = jawab.candidates?.firstOrNull()
                ?.content?.parts?.firstOrNull()?.text
                ?: error("Gemini tidak memberi jawaban")
            Result.success(json.decodeFromString<SaranLaporan>(teks))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun analisisLokal(isi: String): SaranLaporan {
        val lower = isi.lowercase()
        val kategori = when {
            listOf("ac", "lampu", "listrik", "stopkontak", "proyektor").any { it in lower } -> "Listrik & AC"
            listOf("air", "keran", "toilet", "wc", "bocor", "wastafel").any { it in lower } -> "Sanitasi"
            listOf("wifi", "internet", "eduroam", "jaringan", "sinyal").any { it in lower } -> "Jaringan"
            listOf("sampah", "kotor", "bau", "bersih").any { it in lower } -> "Kebersihan"
            else -> "Fasilitas"
        }
        val gedung = when {
            "gku 1" in lower || "gku1" in lower -> "GKU 1"
            "gku 2" in lower || "gku2" in lower -> "GKU 2"
            "gedung e" in lower -> "Gedung E"
            "gedung f" in lower -> "Gedung F"
            "perpustakaan" in lower || "perpus" in lower -> "Perpustakaan"
            "lab" in lower -> "Laboratorium"
            else -> "Tidak disebut"
        }
        val urgensi = when {
            listOf("konslet", "bahaya", "banjir", "mati total", "parah", "darurat").any { it in lower } -> "Tinggi"
            listOf("panas", "bocor", "putus", "rusak", "mati").any { it in lower } -> "Sedang"
            else -> "Rendah"
        }
        val judul = isi.trim().split(Regex("\\s+")).take(6).joinToString(" ")
            .replaceFirstChar { it.uppercase() }
            .ifBlank { "Laporan $kategori" }
        return SaranLaporan(
            judulRingkas = judul,
            kategori = kategori,
            gedung = gedung,
            urgensi = urgensi
        )
    }
}
