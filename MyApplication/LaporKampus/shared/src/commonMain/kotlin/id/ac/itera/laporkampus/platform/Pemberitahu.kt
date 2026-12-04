package id.ac.itera.laporkampus.platform

interface Pemberitahu {
    fun beriTahu(pesan: String)
}

class PemberitahuKonsol : Pemberitahu {
    override fun beriTahu(pesan: String) {
        println("[LaporKampus] $pesan")
    }
}
