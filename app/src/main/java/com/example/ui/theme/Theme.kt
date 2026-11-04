package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = ChromeSilverBright,
    onPrimary = NavyPrimary,
    primaryContainer = NavyDarkSurfaceVariant,
    onPrimaryContainer = ChromeSilverBright,
    secondary = ChromeBlueAccent,
    onSecondary = NavyDarkBackground,
    secondaryContainer = NavySecondary,
    onSecondaryContainer = PureWhite,
    tertiary = ChromeAccent,
    onTertiary = PureWhite,
    background = NavyDarkBackground,
    onBackground = ChromeSilverBright,
    surface = NavyDarkSurface,
    onSurface = ChromeSilverBright,
    surfaceVariant = NavyDarkSurfaceVariant,
    onSurfaceVariant = ChromeSilver,
    outline = ChromeAccent
)

private val LightColorScheme = lightColorScheme(
    primary = NavyPrimary,
    onPrimary = PureWhite,
    primaryContainer = ChromeSilverLight,
    onPrimaryContainer = NavyPrimary,
    secondary = NavySecondary,
    onSecondary = PureWhite,
    secondaryContainer = ChromeSilver,
    onSecondaryContainer = NavyPrimary,
    tertiary = ChromeAccent,
    onTertiary = PureWhite,
    background = Color(0xFFF8FAFC),
    onBackground = NavyPrimary,
    surface = PureWhite,
    onSurface = NavyPrimary,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = NavySecondary,
    outline = ChromeAccent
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

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
