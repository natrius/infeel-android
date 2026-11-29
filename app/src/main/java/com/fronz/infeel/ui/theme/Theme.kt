package com.fronz.infeel.ui.theme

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

private val DarkScheme = darkColorScheme(
    primary = Color(0xFFB39A7A),
    onPrimary = Color(0xFF1B1B23),
    surface = Color(0xFF1B1B23),
    onSurface = Color(0xFFE8E8F0),
    surfaceVariant = Color(0xFF26262F),
    onSurfaceVariant = Color(0xFFC9C9D4),
    secondary = Color(0xFF9AA5B1),
    onSecondary = Color(0xFF1B1B23),
    outline = Color(0xFF3A3A46),
)

private val LightScheme = lightColorScheme(
    primary = Color(0xFF8D7358),
    onPrimary = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF23232B),
    surfaceVariant = Color(0xFFECE9E2),
    onSurfaceVariant = Color(0xFF55555F),
    secondary = Color(0xFF6C7681),
    onSecondary = Color(0xFFFFFFFF),
    outline = Color(0xFFD8D4CB),
)

@Composable
fun InfeelAppTheme(themeMode: String, content: @Composable () -> Unit) {
    val colorScheme = when (themeMode) {
        "light" -> LightScheme
        "dark" -> DarkScheme
        "materialyou" -> {
            val ctx = LocalContext.current
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                if (isSystemInDarkTheme()) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
            } else {
                if (isSystemInDarkTheme()) DarkScheme else LightScheme
            }
        }
        else -> if (isSystemInDarkTheme()) DarkScheme else LightScheme
    }
    MaterialTheme(
        colorScheme = colorScheme,
        content = content,
    )
}
