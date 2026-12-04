package id.ac.itera.pam.rafly.p8

actual fun buatHapticService(): HapticFeedbackService = object : HapticFeedbackService {
    override fun getar(): String = "Desktop JVM: Simulasi getar aktif (Beep)"
}
