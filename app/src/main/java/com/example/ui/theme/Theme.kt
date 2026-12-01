package com.example.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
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

// Tema nocturno: azul marino profundo con acentos dorados.
private val DarkColorScheme = darkColorScheme(
    primary = GoldLight,
    onPrimary = GoldInk,
    primaryContainer = Navy800,
    onPrimaryContainer = GoldLight,
    secondary = Gold,
    onSecondary = GoldInk,
    secondaryContainer = Navy700,
    onSecondaryContainer = WarmWhite,
    tertiary = GoldDeep,
    onTertiary = GoldInk,
    background = Navy950,
    onBackground = Color(0xFFEDE6D6),
    surface = Navy900,
    onSurface = WarmWhite,
    surfaceVariant = Navy800,
    onSurfaceVariant = Color(0xFFC9C2B2),
    surfaceTint = Gold,
    outline = NavyLine,
    outlineVariant = NavyLine,
    error = Color(0xFFF87171),
    onError = Navy950,
    errorContainer = Color(0xFF3B1214),
    onErrorContainer = Color(0xFFFECACA),
    inverseSurface = Paper,
    inverseOnSurface = Navy900,
    scrim = Color(0xCC000000)
)

// Tema diurno: fondo crema, superficies papel, azul institucional y oro.
private val LightColorScheme = lightColorScheme(
    primary = Navy900,
    onPrimary = Paper,
    primaryContainer = GoldWash,
    onPrimaryContainer = Navy900,
    secondary = GoldDeep,
    onSecondary = Paper,
    secondaryContainer = GoldLight,
    onSecondaryContainer = GoldInk,
    tertiary = Gold,
    onTertiary = GoldInk,
    background = Cream,
    onBackground = Ink,
    surface = Paper,
    onSurface = Ink,
    surfaceVariant = CreamSoft,
    onSurfaceVariant = Muted,
    surfaceTint = Gold,
    outline = Line,
    outlineVariant = Line,
    error = Color(0xFFB3261E),
    onError = Color.White,
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
    inverseSurface = Navy900,
    inverseOnSurface = WarmWhite,
    scrim = Color(0x99081221)
)

@Composable
fun LexiaPyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Preserve LexiaPy legal brand palette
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
            val activity = view.context as? Activity ?: return@SideEffect
            val window = activity.window
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = Color.Transparent.toArgb()
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !darkTheme
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
