package id.ac.itera.laporkampus.util

import kotlinx.coroutines.delay

suspend fun <T> ulangi(
    kali: Int = 3,
    jedaAwalMs: Long = 300L,
    aksi: suspend () -> T
): T {
    var jeda = jedaAwalMs
    var terakhir: Throwable? = null
    repeat(kali) {
        try {
            return aksi()
        } catch (t: Throwable) {
            terakhir = t
            delay(jeda)
            jeda *= 2
        }
    }
    throw terakhir ?: IllegalStateException("Operasi gagal")
}
