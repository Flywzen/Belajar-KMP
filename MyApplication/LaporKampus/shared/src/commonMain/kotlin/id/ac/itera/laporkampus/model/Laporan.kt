package id.ac.itera.laporkampus.model

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val kategori: String = "Fasilitas",
    val deskripsi: String = "",
    val fotoUrl: String? = null,
    val status: StatusLaporan = StatusLaporan.Baru
)
