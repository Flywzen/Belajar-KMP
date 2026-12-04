package id.ac.itera.laporkampus.model

fun StatusLaporan.label(): String = when (this) {
    is StatusLaporan.Baru -> "Menunggu"
    is StatusLaporan.Diproses -> "Diproses · $petugas"
    is StatusLaporan.Selesai -> "Selesai · $catatan"
    is StatusLaporan.Ditolak -> "Ditolak · $alasan"
}

fun StatusLaporan.teksRingkas(): String = label()

fun StatusLaporan.kode(): String = when (this) {
    is StatusLaporan.Baru -> "BARU"
    is StatusLaporan.Diproses -> "DIPROSES"
    is StatusLaporan.Selesai -> "SELESAI"
    is StatusLaporan.Ditolak -> "DITOLAK"
}

fun Laporan.ringkas(): String = "#$id $judul ($lokasi) - ${status.label()}"

fun Laporan.adaFoto(): Boolean = !fotoUrl.isNullOrBlank()
