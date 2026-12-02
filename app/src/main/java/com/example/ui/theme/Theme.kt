package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class EditorialColors(
    val headwordRed: Color,
    val grammarTeal: Color,
    val romajiAmber: Color,
    val kanjiPlum: Color,
    val paperCard: Color,
    val paperBorder: Color,
    val highlightBg: Color,
    val offlineGreen: Color,
    val gridLine: Color
)

private val LightEditorialColors = EditorialColors(
    headwordRed = VermilionSeal,
    grammarTeal = MatchaTeal,
    romajiAmber = OchreAmber,
    kanjiPlum = IrisPlum,
    paperCard = WashiCard,
    paperBorder = WashiBorder,
    highlightBg = Color(0xFFFEF3C7),
    offlineGreen = Color(0xFF15803D),
    gridLine = Color(0xFFD6CEC0)
)

private val DarkEditorialColors = EditorialColors(
    headwordRed = VermilionDark,
    grammarTeal = MatchaDark,
    romajiAmber = OchreDark,
    kanjiPlum = IrisDark,
    paperCard = SumiCard,
    paperBorder = SumiBorder,
    highlightBg = Color(0xFF3F3116),
    offlineGreen = Color(0xFF4ADE80),
    gridLine = Color(0xFF3A4254)
)

val LocalEditorialColors = staticCompositionLocalOf { LightEditorialColors }

private val LightColorScheme = lightColorScheme(
    primary = IndigoInk,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCE4F4),
    onPrimaryContainer = IndigoInk,
    secondary = VermilionSeal,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFEE2E2),
    onSecondaryContainer = Color(0xFF7F1D1D),
    tertiary = MatchaTeal,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFCCFBF1),
    onTertiaryContainer = Color(0xFF134E4A),
    background = WashiBackground,
    onBackground = InkPrimary,
    surface = WashiSurface,
    onSurface = InkPrimary,
    surfaceVariant = Color(0xFFECE6DA),
    onSurfaceVariant = InkSecondary,
    outline = WashiBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = IndigoDarkPrimary,
    onPrimary = Color(0xFF0F1B33),
    primaryContainer = Color(0xFF233559),
    onPrimaryContainer = Color(0xFFDCE6FA),
    secondary = VermilionDark,
    onSecondary = Color(0xFF450A0A),
    secondaryContainer = Color(0xFF5C1919),
    onSecondaryContainer = Color(0xFFFECACA),
    tertiary = MatchaDark,
    onTertiary = Color(0xFF042F2E),
    tertiaryContainer = Color(0xFF115E59),
    onTertiaryContainer = Color(0xFFCCFBF1),
    background = SumiBackground,
    onBackground = SumiTextPrimary,
    surface = SumiSurface,
    onSurface = SumiTextPrimary,
    surfaceVariant = Color(0xFF272C38),
    onSurfaceVariant = SumiTextSecondary,
    outline = SumiBorder
)

val KotobaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp)
)

@Composable
fun KotobaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val editorialColors = if (darkTheme) DarkEditorialColors else LightEditorialColors

    CompositionLocalProvider(LocalEditorialColors provides editorialColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = KotobaTypography,
            shapes = KotobaShapes,
            content = content
        )
    }
}
