package id.ac.itera.laporkampus.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object KyotoDuskPalette {
    val MidnightNavy = Color(0xFF0A1633)
    val DeepSlateSurface = Color(0xFF112144)
    val ElevatedNavy = Color(0xFF172D5A)
    val RoyalDuskBlue = Color(0xFF1E3D6E)
    val MistySlate = Color(0xFF8294A8)
    val WarmPeach = Color(0xFFEBAE7E)
    val SunsetOrange = Color(0xFFE66C27)

    val WarmIvory = Color(0xFFFBF8F5)
    val SoftSand = Color(0xFFF2ECE6)
    val CardLight = Color(0xFFFFFFFF)
    val InkLight = Color(0xFFF4F6FA)
}

private val KyotoDarkColorScheme = darkColorScheme(
    primary = KyotoDuskPalette.WarmPeach,
    onPrimary = KyotoDuskPalette.MidnightNavy,
    primaryContainer = KyotoDuskPalette.RoyalDuskBlue,
    onPrimaryContainer = KyotoDuskPalette.InkLight,
    secondary = KyotoDuskPalette.SunsetOrange,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF4A2511),
    onSecondaryContainer = KyotoDuskPalette.WarmPeach,
    tertiary = KyotoDuskPalette.MistySlate,
    onTertiary = KyotoDuskPalette.MidnightNavy,
    background = KyotoDuskPalette.MidnightNavy,
    onBackground = KyotoDuskPalette.InkLight,
    surface = KyotoDuskPalette.DeepSlateSurface,
    onSurface = KyotoDuskPalette.InkLight,
    surfaceVariant = KyotoDuskPalette.ElevatedNavy,
    onSurfaceVariant = KyotoDuskPalette.MistySlate,
    outline = Color(0xFF2B4778)
)

private val KyotoLightColorScheme = lightColorScheme(
    primary = KyotoDuskPalette.RoyalDuskBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCE6F7),
    onPrimaryContainer = KyotoDuskPalette.MidnightNavy,
    secondary = KyotoDuskPalette.SunsetOrange,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFDE8D8),
    onSecondaryContainer = Color(0xFF5A2406),
    tertiary = KyotoDuskPalette.WarmPeach,
    onTertiary = KyotoDuskPalette.MidnightNavy,
    background = KyotoDuskPalette.WarmIvory,
    onBackground = KyotoDuskPalette.MidnightNavy,
    surface = KyotoDuskPalette.CardLight,
    onSurface = KyotoDuskPalette.MidnightNavy,
    surfaceVariant = KyotoDuskPalette.SoftSand,
    onSurfaceVariant = Color(0xFF516278),
    outline = Color(0xFFD5DCE6)
)

private val KyotoTypography = Typography(
    headlineMedium = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.5).sp
    ),
    titleLarge = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium
    )
)

@Composable
fun KyotoDuskTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) KyotoDarkColorScheme else KyotoLightColorScheme
    MaterialTheme(
        colorScheme = colors,
        typography = KyotoTypography,
        content = content
    )
}
