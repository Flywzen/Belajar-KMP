package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.DrafLaporan
import id.ac.itera.laporkampus.data.PenyimpanDraf
import id.ac.itera.laporkampus.data.SumberLaporan
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.platform.Pemberitahu
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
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
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private class DrafPalsu : PenyimpanDraf {
        var data: DrafLaporan? = null
        override fun simpan(judul: String, lokasi: String, kategori: String) {
            data = DrafLaporan(judul, lokasi, kategori)
        }
        override fun ambil(): DrafLaporan? = data
        override fun hapus() { data = null }
    }

    private class SumberPalsu : SumberLaporan {
        val items = MutableStateFlow<List<Laporan>>(emptyList())
        override fun semua(): Flow<List<Laporan>> = items
        override fun byId(id: Int): Flow<Laporan?> = items.map { list -> list.find { it.id == id } }
        override suspend fun tambah(judul: String, lokasi: String, kategori: String, deskripsi: String) {
            items.value = items.value + Laporan(items.value.size + 1, judul, lokasi, kategori, deskripsi)
        }
    }

    private class PemberitahuPalsu : Pemberitahu {
        val log = mutableListOf<String>()
        override fun beriTahu(pesan: String) { log.add(pesan) }
    }

    @Test
    fun kirimValidMenyimpanLaporanDanMenghapusDraf() = runTest(dispatcher) {
        val draf = DrafPalsu()
        val sumber = SumberPalsu()
        val pemberitahu = PemberitahuPalsu()
        val vm = FormLaporanViewModel(draf = draf, sumber = sumber, pemberitahu = pemberitahu)

        assertFalse(vm.uiState.value.bisaKirim)
        vm.ubahJudul("Lampu Lab Mati")
        vm.ubahLokasi("Gedung E R202")
        assertTrue(vm.uiState.value.bisaKirim)
        assertNotNull(draf.data)

        var dipanggil = false
        vm.kirim { dipanggil = true }
        advanceUntilIdle()

        assertTrue(dipanggil)
        assertTrue(vm.uiState.value.sudahTerkirim)
        assertEquals(1, sumber.items.value.size)
        assertEquals("Lampu Lab Mati", sumber.items.value.first().judul)
        assertEquals(null, draf.data)
        assertEquals(1, pemberitahu.log.size)
    }
}
