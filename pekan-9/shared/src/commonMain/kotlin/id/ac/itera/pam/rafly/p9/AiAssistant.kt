package id.ac.itera.pam.rafly.p9

interface AiRepository {
    suspend fun tanya(prompt: String): Result<String>
}

object PromptBuilder {
    fun formatKampusPrompt(pertanyaan: String): String =
        "Peran: Asisten Akademik ITERA.\nPertanyaan Mahasiswa: $pertanyaan"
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
