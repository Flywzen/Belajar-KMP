package id.ac.itera.laporkampus.data

sealed class Status<out T> {
    data object Loading : Status<Nothing>()
    data class Success<T>(val data: T) : Status<T>()
    data class Error(val pesan: String) : Status<Nothing>()
}
