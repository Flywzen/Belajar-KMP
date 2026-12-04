package id.ac.itera.pam.rafly.p7

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.pam.rafly.p7.db.CatatanDb
import kotlin.test.Test
import kotlin.test.assertEquals

class CatatanDbTest {
    private fun buatDbUji(): CatatanDb {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        CatatanDb.Schema.create(driver)
        return CatatanDb(driver)
    }

    @Test
    fun tambahDanHapusCatatanBerhasil() {
        val db = buatDbUji()
        db.catatanQueries.tambah("Tugas P7", "Belajar SQLDelight")
        val list = db.catatanQueries.semua().executeAsList()
        assertEquals(1, list.size)
        db.catatanQueries.hapus(list.first().id)
        assertEquals(0, db.catatanQueries.semua().executeAsList().size)
    }

    @Test
    fun simpanDanAmbilPreferensiBerhasil() {
        val db = buatDbUji()
        db.preferensiQueries.simpan("tema", "kyoto_dusk")
        db.preferensiQueries.simpan("nim", "123140148")
        assertEquals("kyoto_dusk", db.preferensiQueries.ambil("tema").executeAsOneOrNull())
        assertEquals("123140148", db.preferensiQueries.ambil("nim").executeAsOneOrNull())
        assertEquals(2, db.preferensiQueries.semua().executeAsList().size)
    }
}
