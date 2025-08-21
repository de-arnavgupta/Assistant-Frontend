package com.arnavgpt.tbd_assistant.ui.theme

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

// --------- BRAND PALETTE: Iris + Mint + Mango ----------
private val Light = lightColorScheme(
    primary = Color(0xFF4F46E5), onPrimary = Color.White,
    primaryContainer = Color(0xFFE8E7FF), onPrimaryContainer = Color(0xFF1A1C5A),

    secondary = Color(0xFF2DD4BF), onSecondary = Color(0xFF003730),
    secondaryContainer = Color(0xFFCFFAF4), onSecondaryContainer = Color(0xFF0B5F55),

    tertiary = Color(0xFFF59E0B), onTertiary = Color(0xFF3F2A00),
    tertiaryContainer = Color(0xFFFFF3C4), onTertiaryContainer = Color(0xFF3F2A00),

    background = Color(0xFFFCFCFF), onBackground = Color(0xFF101323),
    surface = Color(0xFFFFFFFF), onSurface = Color(0xFF101323),
    surfaceVariant = Color(0xFFE5E7F0), onSurfaceVariant = Color(0xFF4A5062),

    outline = Color(0xFF737995),
    error = Color(0xFFB3261E)
)

private val Dark = darkColorScheme(
    primary = Color(0xFFC4C6FF), onPrimary = Color(0xFF23255B),
    primaryContainer = Color(0xFF3A3F9C), onPrimaryContainer = Color(0xFFE5E7FF),

    secondary = Color(0xFF8FF0E5), onSecondary = Color(0xFF00332D),
    secondaryContainer = Color(0xFF245852), onSecondaryContainer = Color(0xFFA3F7EE),

    tertiary = Color(0xFFFFD08A), onTertiary = Color(0xFF3F2A00),
    tertiaryContainer = Color(0xFF644B11), onTertiaryContainer = Color(0xFFFFE0B2),

    background = Color(0xFF0F1117), onBackground = Color(0xFFE4E7EE),
    surface = Color(0xFF121319), onSurface = Color(0xFFE4E7EE),
    surfaceVariant = Color(0xFF2B2F3B), onSurfaceVariant = Color(0xFFADB3C4),

    outline = Color(0xFF9096A7),
    error = Color(0xFFF2B8B5)
)

/**
 * IMPORTANT:
 * - Keep `dynamicColor = false` initially so Monet does not override our palette.
 * - Once you verify colors on device, you can set `dynamicColor = true`.
 */
@Composable
fun TbdTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val ctx = LocalContext.current
    val scheme =
        if (dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (useDarkTheme) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        } else {
            if (useDarkTheme) Dark else Light
        }

    MaterialTheme(colorScheme = scheme, content = content)
}
