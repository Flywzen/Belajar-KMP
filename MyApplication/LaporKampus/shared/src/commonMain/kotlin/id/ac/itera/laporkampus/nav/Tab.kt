package id.ac.itera.laporkampus.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

data class Tab(
    val rute: Any,
    val label: String,
    val ikon: ImageVector
)

val TAB = listOf(
    Tab(RuteBeranda, "Laporan", Icons.Default.Home),
    Tab(RuteAsisten, "Asisten AI", Icons.Default.Star),
    Tab(RuteProfil, "Profil", Icons.Default.Person)
)
