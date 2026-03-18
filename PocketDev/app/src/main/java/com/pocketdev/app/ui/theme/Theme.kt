package com.pocketdev.app.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// GitHub Dark Theme Color Scheme - Professional coding environment
private val DarkColorScheme = darkColorScheme(
    // Primary colors - Warm coral accent
    primary = BrandPrimary,
    onPrimary = Color.White,
    primaryContainer = SurfaceSecondary,
    onPrimaryContainer = TextPrimary,

    // Secondary colors - GitHub green
    secondary = BrandSecondary,
    onSecondary = Color.White,
    secondaryContainer = SurfaceTertiary,
    onSecondaryContainer = TextPrimary,

    // Tertiary colors - Purple accent
    tertiary = BrandAccent,
    onTertiary = Color.White,
    tertiaryContainer = SurfaceTertiary,
    onTertiaryContainer = TextPrimary,

    // Background colors - GitHub dark backgrounds
    background = BgPrimary,
    onBackground = TextPrimary,

    // Surface colors
    surface = SurfacePrimary,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceSecondary,
    onSurfaceVariant = TextSecondary,

    // Error colors
    error = BrandError,
    onError = Color.White,
    errorContainer = Color(0xFF4D1F1F),
    onErrorContainer = Color(0xFFFFB4AB),

    // Outline colors
    outline = BorderPrimary,
    outlineVariant = BorderSecondary,

    // Inverse colors
    inverseSurface = SurfaceTertiary,
    inverseOnSurface = TextPrimary,
    inversePrimary = BrandPrimary,

    // Additional colors
    scrim = Color.Black,
)

// Light theme not used - always dark for coding
private val LightColorScheme = DarkColorScheme

@Composable
fun PocketDevTheme(
    darkTheme: Boolean = true, // Always use dark theme for coding
    dynamicColor: Boolean = false, // Disable dynamic colors for consistent syntax highlighting
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Set status bar and navigation bar to match our dark theme
            window.statusBarColor = BgPrimary.toArgb()
            window.navigationBarColor = BgPrimary.toArgb()
            // Use light icons on dark background
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
