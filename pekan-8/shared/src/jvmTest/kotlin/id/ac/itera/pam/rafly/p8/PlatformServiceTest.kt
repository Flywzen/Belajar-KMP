package id.ac.itera.pam.rafly.p8

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PlatformServiceTest {
    @Test
    fun appContainerMenyediakanHapticService() {
        val hasil = AppContainer.haptic.getar()
        assertTrue(hasil.isNotBlank())
    }

    @Test
    fun permissionServiceMengelolaAlurIzinKamera() {
        val service = DefaultPermissionService(StatusIzin.DITOLAK_SEKALI)
        assertEquals(StatusIzin.DITOLAK_SEKALI, service.cekIzinKamera())
        assertEquals(StatusIzin.DIIZINKAN, service.mintaIzinKamera())
        assertTrue(service.bukaPengaturanAplikasi().contains("pengaturan"))
    }
}
