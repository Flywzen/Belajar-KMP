package id.ac.itera.pam.rafly.p7

import id.ac.itera.pam.rafly.p7.db.CatatanDb
import kotlin.test.Test
import kotlin.test.assertEquals

class CatatanDbTest {
    @Test
    fun tambahDanHapusCatatanBerhasil() {
        val db = CatatanDb(DriverFactory().createDriver())
        db.catatanQueries.tambah("Tugas P7", "Belajar SQLDelight")
        val list = db.catatanQueries.semua().executeAsList()
        assertEquals(1, list.size)
        db.catatanQueries.hapus(list.first().id)
        assertEquals(0, db.catatanQueries.semua().executeAsList().size)
    }
}
