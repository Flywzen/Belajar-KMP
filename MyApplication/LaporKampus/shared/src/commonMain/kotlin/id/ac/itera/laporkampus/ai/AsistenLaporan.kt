package id.ac.itera.laporkampus.ai

interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}

class AsistenPalsu(
    private val hasil: SaranLaporan = SaranLaporan(
        judulRingkas = "AC Ruang Kuliah Mati",
        kategori = "Listrik & AC",
        gedung = "GKU 1",
        urgensi = "Sedang"
    )
) : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> = Result.success(hasil)
}

class AsistenGagal(
    private val pesan: String = "Layanan AI tidak dapat dihubungi"
) : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException(pesan))
}
