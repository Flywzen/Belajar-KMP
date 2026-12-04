package id.ac.itera.laporkampus

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class FormLaporanUiTest {
    @Test
    fun tombolKirimAktifSetelahJudulDanLokasiDiisi() = runComposeUiTest {
        val vm = FormLaporanViewModel()
        var selesaiDipanggil = false

        setContent {
            FormLaporanScreen(
                selesai = { selesaiDipanggil = true },
                vm = vm
            )
        }

        onNodeWithText("Kirim Laporan").assertIsNotEnabled()
        onNodeWithText("Judul Laporan").performTextInput("Proyektor Mati")
        onNodeWithText("Lokasi / Gedung").performTextInput("GKU 1 R202")
        onNodeWithText("Kirim Laporan").assertIsEnabled().performClick()

        waitUntil(timeoutMillis = 3_000) { selesaiDipanggil }
        assertTrue(selesaiDipanggil)
    }
}
