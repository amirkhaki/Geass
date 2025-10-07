package ir.amirkhaki.geass.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Color definitions from the HTML design
val Primary = Color(0xFF1173D4)
val BackgroundLight = Color(0xFFF6F7F8)
val BackgroundDark = Color(0xFF101922)
val ForegroundLight = Color(0xFF1F2937)
val ForegroundDark = Color(0xFFD1D5DB)
val CardLight = Color(0xFFFFFFFF)
val CardDark = Color(0xFF1E293B)
val BorderLight = Color(0xFFE5E7EB)
val BorderDark = Color(0xFF374151)
val SubtleLight = Color(0xFF9CA3AF)
val SubtleDark = Color(0xFF6B7280)

private val LightColorScheme = lightColorScheme(
    primary = Primary,
    background = BackgroundLight,
    surface = CardLight,
    onPrimary = Color.White,
    onBackground = ForegroundLight,
    onSurface = ForegroundLight,
    outline = BorderLight,
    surfaceVariant = BackgroundLight,
    onSurfaceVariant = SubtleLight
)

private val DarkColorScheme = darkColorScheme(
    primary = Primary,
    background = BackgroundDark,
    surface = CardDark,
    onPrimary = Color.White,
    onBackground = ForegroundDark,
    onSurface = ForegroundDark,
    outline = BorderDark,
    surfaceVariant = BackgroundDark,
    onSurfaceVariant = SubtleDark
)

@Composable
fun GeassTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
