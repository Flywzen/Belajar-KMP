package id.ac.itera.laporkampus.data

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException

sealed class Status<out T> {
    data object Loading : Status<Nothing>()
    data class Success<T>(val data: T) : Status<T>()
    data class Error(val pesan: String) : Status<Nothing>()
}

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil ($kode)"
    in 300..399 -> "Dialihkan ($kode)"
    in 400..499 -> "Permintaan ditolak ($kode)"
    in 500..599 -> "Gangguan server ($kode)"
    else -> "Kode tidak dikenal ($kode)"
}

fun pesanUntuk(error: Throwable): String = when (error) {
    is HttpRequestTimeoutException -> "Koneksi timeout, coba lagi beberapa saat"
    is ClientRequestException -> "Permintaan gagal (${error.response.status.value})"
    is ServerResponseException -> "Server sedang bermasalah (${error.response.status.value})"
    else -> error.message?.takeIf { it.isNotBlank() } ?: "Tidak dapat terhubung ke jaringan"
}
