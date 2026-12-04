package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.flow.Flow

interface SumberLaporan {
    fun semua(): Flow<List<Laporan>>
    fun byId(id: Int): Flow<Laporan?>
    suspend fun tambah(
        judul: String,
        lokasi: String,
        kategori: String = "Fasilitas",
        deskripsi: String = ""
    )
}
