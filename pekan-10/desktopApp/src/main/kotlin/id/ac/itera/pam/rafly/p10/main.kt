package id.ac.itera.pam.rafly.p10

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Pekan 10 - Testing & DI") {
        App()
    }
}
