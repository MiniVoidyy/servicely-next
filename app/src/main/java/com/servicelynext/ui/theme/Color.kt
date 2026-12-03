package com.servicelynext.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// ---------------------------------------------------------------
// Brand colors (Material 3 Expressive accent)
// ---------------------------------------------------------------
private val BrandPrimary = Color(0xFF6366F1)   // vibrant indigo
private val BrandPrimaryContainer = Color(0xFFE0E7FF)
private val BrandSecondary = Color(0xFF0EA5E9) // sky
private val BrandTertiary = Color(0xFF22D3EE)  // cyan
private val BrandError = Color(0xFFF43F5E)     // rose

private val LightColorScheme = lightColorScheme(
    primary = BrandPrimary,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = BrandPrimaryContainer,
    onPrimaryContainer = Color(0xFF1D1E8C),
    secondary = BrandSecondary,
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE0F2FE),
    onSecondaryContainer = Color(0xFF006B9A),
    tertiary = BrandTertiary,
    onTertiary = Color(0xFF003B4D),
    tertiaryContainer = Color(0xFFCCFDFF),
    onTertiaryContainer = Color(0xFF003B4D),
    error = BrandError,
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFDECEC),
    onErrorContainer = Color(0xFF8C1D18),
    background = Color(0xFFFBFAFD),
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1C1B1F),
    surfaceVariant = Color(0xFFF3F0F8),
    onSurfaceVariant = Color(0xFF49454F),
    outline = Color(0xFFE4E0EA),
    outlineVariant = Color(0xFFCAC4D0),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFF313033),
    inverseOnSurface = Color(0xFFF4EFF4),
    inversePrimary = Color(0xFF8A9AFF),
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF8A9AFF),
    onPrimary = Color(0xFF21005D),
    primaryContainer = Color(0xFF4F378B),
    onPrimaryContainer = Color(0xFFEADDFF),
    secondary = Color(0xFF67C9F2),
    onSecondary = Color(0xFF00334D),
    secondaryContainer = Color(0xFF2A4E63),
    onSecondaryContainer = Color(0xFFE0F2FE),
    tertiary = Color(0xFF84ECFF),
    onTertiary = Color(0xFF003B4D),
    tertiaryContainer = Color(0xFF1D4A59),
    onTertiaryContainer = Color(0xFFCCFDFF),
    error = Color(0xFFF43F5E),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFFDECEC),
    background = Color(0xFF0B0C10),
    onBackground = Color(0xFFE6E1E5),
    surface = Color(0xFF111218),
    onSurface = Color(0xFFE6E1E5),
    surfaceVariant = Color(0xFF1C1D26),
    onSurfaceVariant = Color(0xFFCAC4D0),
    outline = Color(0xFF33323A),
    outlineVariant = Color(0xFF29282F),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFFE6E1E5),
    inverseOnSurface = Color(0xFF1C1B1F),
    inversePrimary = Color(0xFF6366F1),
)

/** Resolve the ColorScheme: dynamic wallpaper color (Android 12+) or static fallback. */
@Composable
fun ServicelyNextColorScheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true
): ColorScheme {
    val context = LocalContext.current
    val android12 = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S
    return when {
        dynamicColor && android12 && darkTheme -> dynamicDarkColorScheme(context)
        dynamicColor && android12 -> dynamicLightColorScheme(context)
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
}

@Composable
fun updateSystemBars(darkTheme: Boolean, colorScheme: ColorScheme) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as android.app.Activity).window
            window.statusBarColor = colorScheme.surface.toArgb()
            window.navigationBarColor = colorScheme.surface.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }
}
