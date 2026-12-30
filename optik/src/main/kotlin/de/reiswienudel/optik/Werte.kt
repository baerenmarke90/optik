// Erzeugt. Nicht von Hand ändern.
package de.reiswienudel.optik

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.Hyphens
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val FallbackLightScheme = lightColorScheme(
    primary = Color(0xFF3F5F84),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD3E4FF),
    onPrimaryContainer = Color(0xFF001C38),
    inversePrimary = Color(0xFFA7C8F2),
    secondary = Color(0xFF545F70),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD8E3F8),
    onSecondaryContainer = Color(0xFF111C2B),
    tertiary = Color(0xFF6D5677),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFF6D9FF),
    onTertiaryContainer = Color(0xFF261431),
    background = Color(0xFFF8F9FF),
    onBackground = Color(0xFF191C20),
    surface = Color(0xFFF8F9FF),
    onSurface = Color(0xFF191C20),
    surfaceVariant = Color(0xFFDFE2EB),
    onSurfaceVariant = Color(0xFF43474E),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF2F3FA),
    surfaceContainer = Color(0xFFECEEF4),
    surfaceContainerHigh = Color(0xFFE6E8EE),
    surfaceContainerHighest = Color(0xFFE1E2E8),
    inverseSurface = Color(0xFF2E3135),
    inverseOnSurface = Color(0xFFEFF0F7),
    outline = Color(0xFF73777F),
    outlineVariant = Color(0xFFC3C6CF),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
)

val FallbackDarkScheme = darkColorScheme(
    primary = Color(0xFFA7C8F2),
    onPrimary = Color(0xFF07315A),
    primaryContainer = Color(0xFF26476B),
    onPrimaryContainer = Color(0xFFD3E4FF),
    inversePrimary = Color(0xFF3F5F84),
    secondary = Color(0xFFBCC7DB),
    onSecondary = Color(0xFF263141),
    secondaryContainer = Color(0xFF3C4758),
    onSecondaryContainer = Color(0xFFD8E3F8),
    tertiary = Color(0xFFD9BDE3),
    onTertiary = Color(0xFF3C2947),
    tertiaryContainer = Color(0xFF543F5E),
    onTertiaryContainer = Color(0xFFF6D9FF),
    background = Color(0xFF111418),
    onBackground = Color(0xFFE1E2E8),
    surface = Color(0xFF111418),
    onSurface = Color(0xFFE1E2E8),
    surfaceVariant = Color(0xFF43474E),
    onSurfaceVariant = Color(0xFFC3C6CF),
    surfaceContainerLowest = Color(0xFF0C0E13),
    surfaceContainerLow = Color(0xFF191C20),
    surfaceContainer = Color(0xFF1D2024),
    surfaceContainerHigh = Color(0xFF272A2F),
    surfaceContainerHighest = Color(0xFF32353A),
    inverseSurface = Color(0xFFE1E2E8),
    inverseOnSurface = Color(0xFF2E3135),
    outline = Color(0xFF8D9199),
    outlineVariant = Color(0xFF43474E),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
)

internal object OwnColors {
    fun warning(dark: Boolean) = if (dark) Color(0xFFFFB95C) else Color(0xFF8A5100)
}

internal object PersonColors {
    val light = listOf(
        PersonColor(Color(0xFFD3E4FF), Color(0xFF0B3966)),
        PersonColor(Color(0xFFC4EED0), Color(0xFF0B4F26)),
        PersonColor(Color(0xFFFFDBCB), Color(0xFF6E2A00)),
        PersonColor(Color(0xFFF0DBFF), Color(0xFF4A1C6B)),
        PersonColor(Color(0xFFFFD9E2), Color(0xFF6B1A35)),
        PersonColor(Color(0xFFCCE8E7), Color(0xFF0A4A49)),
    )
    val dark = listOf(
        PersonColor(Color(0xFF26476B), Color(0xFFD3E4FF)),
        PersonColor(Color(0xFF1F5135), Color(0xFFC4EED0)),
        PersonColor(Color(0xFF713716), Color(0xFFFFDBCB)),
        PersonColor(Color(0xFF543F6B), Color(0xFFF0DBFF)),
        PersonColor(Color(0xFF6E2C40), Color(0xFFFFD9E2)),
        PersonColor(Color(0xFF1F4E4D), Color(0xFFCCE8E7)),
    )
}

object OptikType {
    private fun style(size: Double, line: Double, weight: Int, spacing: Double) =
        TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight(weight), fontSize = size.sp, lineHeight = line.sp, letterSpacing = spacing.sp, hyphens = Hyphens.Auto)

    val largeTitle = style(28.0, 36.0, 400, 0.0)
    val heroTitle = style(26.0, 32.0, 500, 0.0)
    val navTitle = style(22.0, 28.0, 400, 0.0)
    val body = style(16.0, 24.0, 400, 0.15)
    val sender = style(16.0, 22.0, 500, 0.0)
    val subhead = style(14.0, 20.0, 400, 0.25)
    val sectionHeader = style(14.0, 20.0, 500, 0.1)
    val button = style(14.0, 20.0, 500, 0.1)
    val small = style(13.0, 18.0, 400, 0.25)
    val footnote = style(12.0, 16.0, 400, 0.4)
    val tiny = style(11.0, 14.0, 400, 0.4)
}

object OptikSize {
    val inset = 16.dp
    val gap = 2.dp
    val cornerOuter = 20.dp
    val cornerInner = 4.dp
    val rowHeight = 56.dp
    val headerHeight = 64.dp
    val touch = 48.dp
    val icon = 24.dp
    val iconGap = 14.dp
    val fieldCorner = 16.dp
    val chipCorner = 8.dp
    val messageCorner = 16.dp
}

object OptikMotion {
    const val page = 250
    const val leave = 150
    const val swap = 200
}
