package id.ac.itera.pam.rafly.p5

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Pekan 5 - Navigasi KMP") {
        App()
    }
}
