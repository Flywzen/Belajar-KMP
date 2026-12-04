package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.ai.AsistenLaporan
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
import kotlin.test.assertNotNull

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
    fun analisisKeluhanKosongMenampilkanError() = runTest(dispatcher) {
        val vm = AsistenViewModel(object : AsistenLaporan {
            override suspend fun sarankan(isi: String): Result<SaranLaporan> =
                Result.success(SaranLaporan("Judul", "Fasilitas", "GKU 1", "Sedang"))
        })
        vm.analisis()
        assertNotNull(vm.uiState.value.error)
    }

    @Test
    fun analisisBerhasilMengisiSaran() = runTest(dispatcher) {
        val expected = SaranLaporan("AC GKU 2 Bocor", "Listrik & AC", "GKU 2", "Tinggi")
        val vm = AsistenViewModel(object : AsistenLaporan {
            override suspend fun sarankan(isi: String): Result<SaranLaporan> = Result.success(expected)
        })
        vm.ubahIsi("AC di GKU 2 bocor parah")
        vm.analisis()
        advanceUntilIdle()
        assertEquals(expected, vm.uiState.value.saran)
    }
}
