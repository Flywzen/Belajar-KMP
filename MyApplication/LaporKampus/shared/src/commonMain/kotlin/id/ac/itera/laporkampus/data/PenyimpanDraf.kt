package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.db.DrafQueries

data class DrafLaporan(
    val judul: String,
    val lokasi: String,
    val kategori: String = "Fasilitas"
)

interface PenyimpanDraf {
    fun simpan(judul: String, lokasi: String, kategori: String = "Fasilitas")
    fun ambil(): DrafLaporan?
    fun hapus()
}

class PenyimpanDrafDb(private val q: DrafQueries) : PenyimpanDraf {
    override fun simpan(judul: String, lokasi: String, kategori: String) {
        q.simpanDraf(judul, lokasi, kategori)
    }

    override fun ambil(): DrafLaporan? =
        q.ambilDraf().executeAsOneOrNull()?.let {
            DrafLaporan(it.judul, it.lokasi, it.kategori)
        }

    override fun hapus() {
        q.hapusDraf()
    }
}
