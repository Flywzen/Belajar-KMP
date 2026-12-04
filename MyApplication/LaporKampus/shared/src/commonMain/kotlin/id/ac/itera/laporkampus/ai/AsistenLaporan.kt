package id.ac.itera.laporkampus.ai

interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}
