package com.jnarvaez.proyecto_final_ejemplo23858.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = YellowPrimary,
    onPrimary = BgDark,
    secondary = YellowLight,
    background = BgDark,
    surface = CardDark,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    error = RedAccent
)

@Composable
fun Proyecto_final_ejemplo23858Theme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}