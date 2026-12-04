package id.ac.itera.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.db.LaporanEntity
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SumberLaporanOffline(
    private val db: LaporKampusDb
) : SumberLaporan {

    init {
        val ada = db.laporanQueries.semua().executeAsList()
        if (ada.isEmpty()) {
            isiDataAwal()
        }
    }

    private fun isiDataAwal() {
        val q = db.laporanQueries
        q.simpan(
            1,
            "Proyektor Ruang 201 Tidak Menyala",
            "GKU 1 · Lantai 2 R201",
            "Fasilitas",
            "Lampu indikator proyektor berkedip merah dan tidak menampilkan gambar ke layar.",
            "BARU",
            null
        )
        q.simpan(
            2,
            "AC Bocor & Kurang Dingin",
            "GKU 2 · Lantai 3 R305",
            "Listrik & AC",
            "Air menetes dari unit indoor AC sebelah kanan dan suhu ruangan terasa panas.",
            "DIPROSES",
            "Pak Joko (Teknisi)"
        )
        q.simpan(
            3,
            "Keran Wastafel Toilet Lt. 1 Bocor",
            "Perpustakaan · Lantai 1",
            "Sanitasi",
            "Keran air terus mengalir meskipun sudah diputar penuh, lantai jadi licin.",
            "SELESAI",
            "Keran baru telah diganti"
        )
        q.simpan(
            4,
            "WiFi Eduroam Sering Putus",
            "Gedung E · Lab Komputer 2",
            "Jaringan",
            "Koneksi WiFi terputus setiap 5 menit saat praktikum pemrograman berlangsung.",
            "DIPROSES",
            "Tim UPT TIK"
        )
    }

    override fun semua(): Flow<List<Laporan>> =
        db.laporanQueries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { list -> list.map { it.toModel() } }

    override fun byId(id: Int): Flow<Laporan?> =
        db.laporanQueries.byId(id.toLong())
            .asFlow()
            .mapToOneOrNull(Dispatchers.Default)
            .map { it?.toModel() }

    override suspend fun tambah(
        judul: String,
        lokasi: String,
        kategori: String,
        deskripsi: String
    ) {
        val current = db.laporanQueries.semua().executeAsList()
        val nextId = (current.maxOfOrNull { it.id } ?: 0L) + 1L
        db.laporanQueries.simpan(
            id = nextId,
            judul = judul.trim(),
            lokasi = lokasi.trim(),
            kategori = kategori.trim().ifEmpty { "Fasilitas" },
            deskripsi = deskripsi.trim(),
            status = "BARU",
            petugas = null
        )
    }

    private fun LaporanEntity.toModel(): Laporan = Laporan(
        id = id.toInt(),
        judul = judul,
        lokasi = lokasi,
        kategori = kategori,
        deskripsi = deskripsi,
        status = when (status) {
            "DIPROSES" -> StatusLaporan.Diproses(petugas ?: "Tim Sarpras")
            "SELESAI" -> StatusLaporan.Selesai(petugas ?: "Selesai ditangani")
            "DITOLAK" -> StatusLaporan.Ditolak(petugas ?: "Tidak memenuhi syarat")
            else -> StatusLaporan.Baru
        }
    )
}
