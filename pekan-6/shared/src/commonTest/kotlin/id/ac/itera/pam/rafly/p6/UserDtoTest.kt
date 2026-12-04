package id.ac.itera.pam.rafly.p6

import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

class UserDtoTest {
    @Test
    fun decodeUserJsonBerhasil() {
        val json = Json { ignoreUnknownKeys = true }
        val user = json.decodeFromString<UserDto>("""{"id":1,"name":"Rafly","email":"rafly@itera.ac.id","username":"rafly148"}""")
        assertEquals("Rafly", user.name)
        assertEquals("rafly148", user.username)
    }
}
