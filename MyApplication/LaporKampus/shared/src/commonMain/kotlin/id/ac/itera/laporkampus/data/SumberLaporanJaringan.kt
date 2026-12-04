package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberLaporanJaringan(private val api: LaporanApi) : SumberLaporan {
    override fun semua(): Flow<List<Laporan>> = flow {
        emit(api.ambilSemua().map { it.toModel() })
    }

    override fun byId(id: Int): Flow<Laporan?> = flow {
        emit(api.ambilById(id).toModel())
    }

    override suspend fun tambah(
        judul: String,
        lokasi: String,
        kategori: String,
        deskripsi: String
    ) {
        // Endpoint publik jsonplaceholder bersifat read-only
    }
}
