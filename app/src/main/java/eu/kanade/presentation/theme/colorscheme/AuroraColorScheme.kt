package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object AuroraColorScheme : BaseColorScheme() {

    // RWibu simplified palette: warm neutral paper/ink with one amber accent.
    val rwibuAccent = Color(0xFFE9A44C)
    val rwibuAccentLight = Color(0xFFA84A00)

    val rwibuInkBg = Color(0xFF12100D)
    val rwibuInkSurface = Color(0xFF1A1714)
    val rwibuPaper = Color(0xFFFAF7F2)
    val rwibuSheet = Color(0xFFFFFFFF)

    override val darkScheme = darkColorScheme(
        primary = rwibuAccent,
        onPrimary = Color(0xFF2A1700),
        primaryContainer = Color(0xFF4A3110),
        onPrimaryContainer = Color(0xFFFFE0BC),

        secondary = Color(0xFFC4BCB2),
        onSecondary = Color(0xFF2E2822),
        secondaryContainer = Color(0xFF3B342D),
        onSecondaryContainer = Color(0xFFEAE2D8),

        tertiary = Color(0xFF9E968C),
        onTertiary = Color(0xFF1C1917),
        tertiaryContainer = Color(0xFF403A33),
        onTertiaryContainer = Color(0xFFE6DFD5),

        background = rwibuInkBg,
        onBackground = Color(0xFFF0EBE4),

        surface = rwibuInkSurface,
        onSurface = Color(0xFFF0EBE4),
        surfaceVariant = Color(0xFF28231E),
        onSurfaceVariant = Color(0xFFC9C0B6),

        surfaceContainerLowest = Color(0xFF0C0A08),
        surfaceContainerLow = Color(0xFF15120F),
        surfaceContainer = Color(0xFF1E1A16),
        surfaceContainerHigh = Color(0xFF26211C),
        surfaceContainerHighest = Color(0xFF2E2822),

        outline = Color(0xFF978E84),
        outlineVariant = Color(0xFF3D3630),

        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),

        inverseSurface = Color(0xFFF0EBE4),
        inverseOnSurface = Color(0xFF1E1A16),
        inversePrimary = rwibuAccentLight,

        surfaceTint = rwibuAccent,
        scrim = Color.Black,
    )

    override val lightScheme = lightColorScheme(
        primary = rwibuAccentLight,
        onPrimary = Color.White,
        primaryContainer = Color(0xFFFFE7D1),
        onPrimaryContainer = Color(0xFF331200),

        secondary = Color(0xFF6B6259),
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFEDE6DD),
        onSecondaryContainer = Color(0xFF221A14),

        tertiary = Color(0xFF837A70),
        onTertiary = Color.White,
        tertiaryContainer = Color(0xFFEFEAE2),
        onTertiaryContainer = Color(0xFF1D1712),

        background = rwibuPaper,
        onBackground = Color(0xFF1C1917),

        surface = rwibuSheet,
        onSurface = Color(0xFF1C1917),
        surfaceVariant = Color(0xFFF1EDE6),
        onSurfaceVariant = Color(0xFF57534E),

        surfaceContainerLowest = Color.White,
        surfaceContainerLow = Color(0xFFFAF7F2),
        surfaceContainer = Color(0xFFF4F0EA),
        surfaceContainerHigh = Color(0xFFEDE8E0),
        surfaceContainerHighest = Color(0xFFE6E1D8),

        outline = Color(0xFF8A8178),
        outlineVariant = Color(0xFFDDD6CC),

        error = Color(0xFFBA1A1A),
        onError = Color.White,
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),

        inverseSurface = Color(0xFF302C28),
        inverseOnSurface = Color(0xFFFAF7F2),
        inversePrimary = rwibuAccent,

        surfaceTint = rwibuAccentLight,
        scrim = Color.Black,
    )
}
