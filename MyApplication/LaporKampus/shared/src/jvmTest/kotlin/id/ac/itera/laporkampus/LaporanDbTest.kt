package id.ac.itera.laporkampus

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.PenyimpanDrafDb
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.db.LaporKampusDb
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class LaporanDbTest {
    @Test
    fun seedDataDanTambahLaporanBerhasil() = runBlocking {
        val db = LaporKampusDb(DriverFactory(JdbcSqliteDriver.IN_MEMORY).createDriver())
        val sumber = SumberLaporanOffline(db)
        val awal = sumber.semua().first()
        assertEquals(4, awal.size)

        sumber.tambah("Kursi Patah", "GKU 1 R104", "Fasilitas", "Sandaran kursi patah")
        val sesudah = sumber.semua().first()
        assertEquals(5, sesudah.size)
        assertEquals("Kursi Patah", sesudah.first().judul)
    }

    @Test
    fun simpanAmbilDanHapusDraf() {
        val db = LaporKampusDb(DriverFactory(JdbcSqliteDriver.IN_MEMORY).createDriver())
        val draf = PenyimpanDrafDb(db.drafQueries)
        draf.simpan("WiFi Mati", "Gedung E", "Jaringan")
        val diambil = draf.ambil()
        assertNotNull(diambil)
        assertEquals("WiFi Mati", diambil.judul)
        draf.hapus()
        assertNull(draf.ambil())
    }
}
