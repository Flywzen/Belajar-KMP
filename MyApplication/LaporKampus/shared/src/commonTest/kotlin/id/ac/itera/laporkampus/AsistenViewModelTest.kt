package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.ai.AsistenGagal
import id.ac.itera.laporkampus.ai.AsistenPalsu
import id.ac.itera.laporkampus.ai.SaranLaporan
import id.ac.itera.laporkampus.ui.AsistenViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun keadaanAwalKosongDanKeluhanKosongMenampilkanError() = runTest(dispatcher) {
        val vm = AsistenViewModel(AsistenPalsu())
        assertEquals("", vm.uiState.value.isi)
        assertNull(vm.uiState.value.saran)
        assertFalse(vm.uiState.value.sedangLoading)

        vm.analisis()
        assertNotNull(vm.uiState.value.error)
    }

    @Test
    fun analisisBerhasilMengisiSaran() = runTest(dispatcher) {
        val expected = SaranLaporan("AC GKU 2 Bocor", "Listrik & AC", "GKU 2", "Tinggi")
        val vm = AsistenViewModel(AsistenPalsu(expected))
        vm.ubahIsi("AC di GKU 2 bocor parah")
        vm.analisis()
        advanceUntilIdle()
        assertEquals(expected, vm.uiState.value.saran)
        assertNull(vm.uiState.value.error)
    }

    @Test
    fun analisisGagalMenampilkanErrorTanpaCrash() = runTest(dispatcher) {
        val vm = AsistenViewModel(AsistenGagal("Timeout menghubungi Gemini"))
        vm.ubahIsi("WiFi perpustakaan putus-putus")
        vm.analisis()
        advanceUntilIdle()
        assertNull(vm.uiState.value.saran)
        assertEquals("Timeout menghubungi Gemini", vm.uiState.value.error)
        assertFalse(vm.uiState.value.sedangLoading)
    }
}
