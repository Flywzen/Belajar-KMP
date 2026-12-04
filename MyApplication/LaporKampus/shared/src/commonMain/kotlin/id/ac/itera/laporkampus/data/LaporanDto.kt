package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    val title: String,
    val body: String = "",
    val userId: Int = 1
) {
    fun toModel(): Laporan = Laporan(
        id = id,
        judul = title.replaceFirstChar { it.uppercase() },
        lokasi = "Gedung ${(id % 5) + 1} · ITERA",
        kategori = when (id % 4) {
            0 -> "Listrik & AC"
            1 -> "Fasilitas"
            2 -> "Jaringan"
            else -> "Sanitasi"
        },
        deskripsi = body.ifBlank { "Laporan fasilitas kampus #$id" },
        status = when (id % 3) {
            0 -> StatusLaporan.Selesai("Sudah ditangani tim teknis")
            1 -> StatusLaporan.Diproses("Tim Sarpras")
            else -> StatusLaporan.Baru
        }
    )
}
