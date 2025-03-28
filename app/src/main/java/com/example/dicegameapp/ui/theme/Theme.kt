package com.example.dicegameapp.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 🎨 Dark Theme Colors
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFFF9800),  // Orange
    secondary = Color(0xFF4CAF50),  // Green
    background = Color(0xFF1C1C1C),  // Dark Background
    surface = Color(0xFF1E1E1E),  // Dark Surface
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun DiceGameTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}
