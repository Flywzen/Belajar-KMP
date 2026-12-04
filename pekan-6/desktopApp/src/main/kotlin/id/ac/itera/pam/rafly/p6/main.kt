package id.ac.itera.pam.rafly.p6

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Pekan 6 - REST API Ktor") {
        App()
    }
}
