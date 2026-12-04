package id.ac.itera.laporkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class SaranLaporan(
    val judulRingkas: String = "",
    val kategori: String,
    val gedung: String,
    val urgensi: String
)
