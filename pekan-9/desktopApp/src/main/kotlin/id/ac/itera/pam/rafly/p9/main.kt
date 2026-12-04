package id.ac.itera.pam.rafly.p9

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Pekan 9 - Integrasi AI API") {
        App()
    }
}
