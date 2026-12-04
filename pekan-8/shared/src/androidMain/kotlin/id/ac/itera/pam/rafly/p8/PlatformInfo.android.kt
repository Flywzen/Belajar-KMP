package id.ac.itera.pam.rafly.p8

actual fun buatHapticService(): HapticFeedbackService = object : HapticFeedbackService {
    override fun getar(): String = "Android Vibrator siap dijalankan"
}
