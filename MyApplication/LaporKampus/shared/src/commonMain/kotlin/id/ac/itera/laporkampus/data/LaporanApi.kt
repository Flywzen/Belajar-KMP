package id.ac.itera.laporkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun buatClientLaporan(): HttpClient = HttpClient {
    expectSuccess = true
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 12_000
    }
}

class LaporanApi(
    private val client: HttpClient,
    private val baseUrl: String = "https://jsonplaceholder.typicode.com"
) {
    suspend fun ambilSemua(): List<LaporanDto> =
        client.get("$baseUrl/posts?_limit=10").body()

    suspend fun ambilById(id: Int): LaporanDto =
        client.get("$baseUrl/posts/$id").body()
}
