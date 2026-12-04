package id.ac.itera.pam.rafly.p8

interface HapticFeedbackService {
    fun getar(): String
}

enum class StatusIzin {
    DIIZINKAN,
    DITOLAK_SEKALI,
    DITOLAK_PERMANEN
}

interface PermissionService {
    fun cekIzinKamera(): StatusIzin
    fun mintaIzinKamera(): StatusIzin
    fun bukaPengaturanAplikasi(): String
}

class DefaultPermissionService(
    private var status: StatusIzin = StatusIzin.DITOLAK_SEKALI
) : PermissionService {
    override fun cekIzinKamera(): StatusIzin = status
    override fun mintaIzinKamera(): StatusIzin {
        status = when (status) {
            StatusIzin.DITOLAK_SEKALI -> StatusIzin.DIIZINKAN
            else -> status
        }
        return status
    }
    override fun bukaPengaturanAplikasi(): String = "Membuka pengaturan izin aplikasi (123140148)"
}

expect fun buatHapticService(): HapticFeedbackService

object AppContainer {
    val haptic: HapticFeedbackService by lazy { buatHapticService() }
    val permission: PermissionService by lazy { DefaultPermissionService() }
}
