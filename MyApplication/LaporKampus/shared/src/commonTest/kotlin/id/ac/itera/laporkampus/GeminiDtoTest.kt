package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.ai.permintaan
import id.ac.itera.laporkampus.ai.susunPrompt
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GeminiDtoTest {
    @Test
    fun permintaanMemilikiSchemaJson() {
        val req = permintaan(susunPrompt("Proyektor rusak di GKU 1"))
        assertEquals("application/json", req.generationConfig?.responseMimeType)
        assertTrue(req.contents.first().parts.first().text!!.contains("Proyektor rusak"))
    }
}
