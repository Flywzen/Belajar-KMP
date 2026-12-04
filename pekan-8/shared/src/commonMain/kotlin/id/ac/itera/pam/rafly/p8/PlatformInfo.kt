package id.ac.itera.pam.rafly.p8

interface HapticFeedbackService {
    fun getar(): String
}

expect fun buatHapticService(): HapticFeedbackService

object AppContainer {
    val haptic: HapticFeedbackService by lazy { buatHapticService() }
}
