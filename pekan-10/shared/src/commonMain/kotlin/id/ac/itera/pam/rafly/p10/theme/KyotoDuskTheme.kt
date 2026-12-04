package id.ac.itera.pam.rafly.p10.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object KyotoColors {
    val MidnightNavy = Color(0xFF0A1633)
    val DeepSurface = Color(0xFF112144)
    val RoyalDuskBlue = Color(0xFF1E3D6E)
    val MistySlate = Color(0xFF8294A8)
    val WarmPeach = Color(0xFFEBAE7E)
    val SunsetOrange = Color(0xFFE66C27)
}

private val Scheme = darkColorScheme(
    primary = KyotoColors.WarmPeach,
    onPrimary = KyotoColors.MidnightNavy,
    primaryContainer = KyotoColors.RoyalDuskBlue,
    onPrimaryContainer = Color(0xFFF4F6FA),
    secondary = KyotoColors.SunsetOrange,
    onSecondary = Color.White,
    background = KyotoColors.MidnightNavy,
    onBackground = Color(0xFFF4F6FA),
    surface = KyotoColors.DeepSurface,
    onSurface = Color(0xFFF4F6FA),
    surfaceVariant = Color(0xFF172D5A),
    onSurfaceVariant = KyotoColors.MistySlate
)

@Composable
fun KyotoDuskTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Scheme, content = content)
}
