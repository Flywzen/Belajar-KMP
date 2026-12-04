package id.ac.itera.pam.rafly.p6

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

sealed interface UsersUiState {
    data object Loading : UsersUiState
    data class Success(val users: List<UserDto>) : UsersUiState
    data class Error(val pesan: String) : UsersUiState
}

fun pesanUntuk(error: Throwable): String = when (error) {
    is HttpRequestTimeoutException -> "Koneksi timeout, coba lagi beberapa saat"
    is ClientRequestException -> "Permintaan gagal (${error.response.status.value})"
    is ServerResponseException -> "Server sedang bermasalah (${error.response.status.value})"
    else -> error.message?.takeIf { it.isNotBlank() } ?: "Tidak dapat terhubung ke jaringan"
}

@Serializable
data class UserDto(
    val id: Int,
    val name: String,
    val email: String,
    val username: String
)

class UserRepository(private val client: HttpClient) {
    suspend fun ambilUsers(): Result<List<UserDto>> = runCatching {
        client.get("https://jsonplaceholder.typicode.com/users").body()
    }

    companion object {
        fun buatClient(): HttpClient = HttpClient {
            expectSuccess = true
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
        }
    }
}
