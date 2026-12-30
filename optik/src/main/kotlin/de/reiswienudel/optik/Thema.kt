package de.reiswienudel.optik

import android.content.Context
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Typography
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext

/** Einstellung „Darstellung“. */
enum class ThemeMode { SYSTEM, LIGHT, DARK }

@Composable
fun ThemeMode.isDark() = if (this == ThemeMode.SYSTEM) isSystemInDarkTheme() else this == ThemeMode.DARK

private val LocalDark = staticCompositionLocalOf { false }

/** Die Palette: vom Hintergrundbild, wo Android das kann (ab 12), sonst unsere eigene. Auch für gewöhnliche Views. */
fun optikScheme(context: Context, dark: Boolean): ColorScheme = when {
    Build.VERSION.SDK_INT < 31 -> plainScheme(dark)
    dark -> dynamicDarkColorScheme(context)
    else -> dynamicLightColorScheme(context)
}

private fun plainScheme(dark: Boolean) = if (dark) FallbackDarkScheme else FallbackLightScheme

/** Unsere Stufen dort, wo Bausteine von Material sie von selbst nehmen: Text, Knöpfe, Titel von Fenstern. */
private val OptikTypography = Typography(
    headlineSmall = OptikType.navTitle, titleLarge = OptikType.navTitle, titleSmall = OptikType.sectionHeader,
    bodyLarge = OptikType.body, bodyMedium = OptikType.subhead, bodySmall = OptikType.footnote, labelLarge = OptikType.button,
)

/** Farben, Schrift und Bewegung für alles darin. Mit [dynamic] = `false` gilt überall unsere Palette. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun OptikTheme(dark: Boolean = isSystemInDarkTheme(), dynamic: Boolean = true, content: @Composable () -> Unit) {
    val scheme = if (dynamic) optikScheme(LocalContext.current, dark) else plainScheme(dark)
    CompositionLocalProvider(LocalDark provides dark) {
        MaterialTheme(colorScheme = scheme, motionScheme = MotionScheme.expressive(), typography = OptikTypography, content = content)
    }
}

/** Die Farben von Material unter eigenen Namen, zu holen über `Optik.colors`. */
class OptikColors internal constructor(scheme: ColorScheme, val isDark: Boolean) {
    /** Hinter den Zeilen, also die ganze Seite. */
    val groupedBackground = scheme.surface

    /** Fläche einer Zeile. */
    val cell = scheme.surfaceContainer
    val accent = scheme.primary
    val label = scheme.onSurface
    val secondaryLabel = scheme.onSurfaceVariant

    /** Zurückhaltend getönt, etwa hinter einem großen Symbol. Darauf gehört [onTonal]. */
    val tonal = scheme.secondaryContainer
    val onTonal = scheme.onSecondaryContainer
    val outline = scheme.outline
    val destructive = scheme.error

    /** Braucht Aufmerksamkeit, ist aber kein Fehler. */
    val warning = OwnColors.warning(isDark)
}

object Optik {
    val colors: OptikColors
        @Composable @ReadOnlyComposable get() = OptikColors(MaterialTheme.colorScheme, LocalDark.current)
}
