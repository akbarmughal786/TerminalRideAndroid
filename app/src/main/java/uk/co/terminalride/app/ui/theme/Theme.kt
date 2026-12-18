package uk.co.terminalride.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Exact palette from terminalride.co.uk style.css
val Ink = Color(0xFF0F1B2D)
val InkSoft = Color(0xFF16263D)
val LineInk = Color(0xFF2A3B54)
val Paper = Color(0xFFEFF1EC)
val PaperRaised = Color(0xFFFFFFFF)
val Line = Color(0xFFD9DCD5)
val Amber = Color(0xFFFFB020)
val AmberDim = Color(0xFFB87F13)
val Teal = Color(0xFF167C74)
val TealSoft = Color(0xFFE3F1EF)
val TextPrimary = Color(0xFF14202E)
val TextMuted = Color(0xFF5B6472)
val TextOnInk = Color(0xFFF3F5F4)
val TextOnInkMuted = Color(0xFFA9B4C2)
val WhatsAppGreen = Color(0xFF25D366)
val DangerRed = Color(0xFFD32F2F)

private val TerminalRideColorScheme = lightColorScheme(
    primary = Amber,
    onPrimary = Ink,
    secondary = Teal,
    onSecondary = Color.White,
    tertiary = InkSoft,
    background = Paper,
    onBackground = TextPrimary,
    surface = PaperRaised,
    onSurface = TextPrimary,
    surfaceVariant = Paper,
    onSurfaceVariant = TextMuted,
    outline = Line
)

private val TerminalRideTypography = Typography(
    headlineMedium = TextStyle(
        fontWeight = FontWeight.ExtraBold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        letterSpacing = (-0.3).sp
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 19.sp,
        lineHeight = 25.sp
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        letterSpacing = 0.6.sp
    )
)

@Composable
fun TerminalRideTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TerminalRideColorScheme,
        typography = TerminalRideTypography,
        content = content
    )
}
