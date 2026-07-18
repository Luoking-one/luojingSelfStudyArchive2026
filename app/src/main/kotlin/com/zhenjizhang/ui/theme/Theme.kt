package com.zhenjizhang.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = White,
    secondary = SurfaceLight,
    onSecondary = Ink,
    background = Bg1,
    onBackground = Ink,
    surface = BgCard,
    onSurface = Ink,
    error = Danger,
    onError = White,
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryLight,
    onPrimary = White,
    secondary = SurfaceDark,
    onSecondary = White,
    background = SurfaceDark,
    onBackground = White,
    surface = SurfaceDark,
    onSurface = White,
    error = DangerLight,
    onError = White,
)

@Composable
fun ZhenJiZhangTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
