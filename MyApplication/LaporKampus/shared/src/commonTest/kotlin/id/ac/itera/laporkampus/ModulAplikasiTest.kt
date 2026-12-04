package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.AsistenPalsu
import id.ac.itera.laporkampus.data.DrafLaporan
import id.ac.itera.laporkampus.data.PenyimpanDraf
import id.ac.itera.laporkampus.data.SumberLaporan
import id.ac.itera.laporkampus.di.uiModule
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.platform.Pemberitahu
import id.ac.itera.laporkampus.platform.PemberitahuKonsol
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.ui.ProfilViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertNotNull

class ModulAplikasiTest {
    @AfterTest
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun semuaViewModelDapatDiresolveDariKoin() {
        val modulUji = module {
            single<SumberLaporan> {
                object : SumberLaporan {
                    override fun semua(): Flow<List<Laporan>> = flowOf(emptyList())
                    override fun byId(id: Int): Flow<Laporan?> = flowOf(null)
                    override suspend fun tambah(judul: String, lokasi: String, kategori: String, deskripsi: String) {}
                }
            }
            single<PenyimpanDraf> {
                object : PenyimpanDraf {
                    override fun simpan(judul: String, lokasi: String, kategori: String) {}
                    override fun ambil(): DrafLaporan? = null
                    override fun hapus() {}
                }
            }
            single<Pemberitahu> { PemberitahuKonsol() }
            single<AsistenLaporan> { AsistenPalsu() }
        }

        val koin = startKoin { modules(modulUji, uiModule) }.koin
        assertNotNull(koin.get<DaftarViewModel>())
        assertNotNull(koin.get<FormLaporanViewModel>())
        assertNotNull(koin.get<AsistenViewModel>())
        assertNotNull(koin.get<ProfilViewModel>())
    }
}
