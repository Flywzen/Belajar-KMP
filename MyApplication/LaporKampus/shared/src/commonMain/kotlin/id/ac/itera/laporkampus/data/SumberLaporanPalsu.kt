package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

class SumberLaporanPalsu {
    fun pantau(laporanAwal: Laporan): Flow<Laporan> = flow {
        emit(laporanAwal.copy(status = StatusLaporan.Baru))
        delay(600)
        emit(laporanAwal.copy(status = StatusLaporan.Diproses("Pak Joko")))
        delay(600)
        emit(laporanAwal.copy(status = StatusLaporan.Selesai("Perbaikan selesai")))
    }

    suspend fun muatDetail(laporan: Laporan): Laporan = withContext(Dispatchers.IO) {
        delay(300)
        laporan
    }
}
