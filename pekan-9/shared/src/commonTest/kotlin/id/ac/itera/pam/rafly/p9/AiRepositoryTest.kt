package id.ac.itera.pam.rafly.p9

import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertTrue

class AiRepositoryTest {
    @Test
    fun promptBuilderDanFallbackAiBerfungsi() = runBlocking {
        val repo = SmartFallbackAiRepository()
        val prompt = PromptBuilder.formatKampusPrompt("Apa itu KMP?")
        val hasil = repo.tanya(prompt).getOrThrow()
        assertTrue(hasil.contains("Kotlin Multiplatform"))
    }

    @Test
    fun realAiRepositoryFallbackSaatApiKeyKosong() = runBlocking {
        val repo = RealAiRepository(apiKey = "")
        val hasil = repo.tanya("Bagaimana cek jadwal kuliah?").getOrThrow()
        assertTrue(hasil.contains("SIAKAD ITERA"))
    }
}
