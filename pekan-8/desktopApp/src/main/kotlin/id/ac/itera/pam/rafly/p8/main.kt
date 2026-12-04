package id.ac.itera.pam.rafly.p8

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Pekan 8 - Platform Specific & DI") {
        App()
    }
}
