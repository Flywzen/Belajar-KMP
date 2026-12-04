package id.ac.itera.laporkampus.ai

fun susunPrompt(keluhan: String): String = """
    Kamu adalah asisten pengelompokan laporan fasilitas kampus ITERA.
    Analisis keluhan mahasiswa berikut dan kembalikan JSON dengan field:
    - judulRingkas: judul laporan singkat (maks 6 kata)
    - kategori: pilih salah satu [Fasilitas, Listrik & AC, Sanitasi, Jaringan, Kebersihan]
    - gedung: nama gedung/lokasi jika disebut, atau "Tidak disebut"
    - urgensi: pilih salah satu [Rendah, Sedang, Tinggi]

    Keluhan:
    "$keluhan"
""".trimIndent()
