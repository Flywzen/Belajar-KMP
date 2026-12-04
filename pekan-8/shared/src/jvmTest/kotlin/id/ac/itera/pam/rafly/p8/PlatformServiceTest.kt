package id.ac.itera.pam.rafly.p8

import kotlin.test.Test
import kotlin.test.assertTrue

class PlatformServiceTest {
    @Test
    fun appContainerMenyediakanHapticService() {
        val hasil = AppContainer.haptic.getar()
        assertTrue(hasil.isNotBlank())
    }
}
