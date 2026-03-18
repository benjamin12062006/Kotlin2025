package com.proyecto

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.proyecto.data.SessionCache

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF6A66FF),
    onPrimary = Color.White,
    primaryContainer = Color(0xFF4A46D8),
    onPrimaryContainer = Color.White,
    secondary = Color(0xFF6A66FF),
    onSecondary = Color.White,
    background = Color(0xFF000000),
    onBackground = Color.White,
    surface = Color(0xFF111111),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF1A1A1A),
    onSurfaceVariant = Color(0xFFE0E0E0),
    outline = Color(0xFF333333),
    error = Color(0xFFFF6B6B),
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF6A66FF),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE8E7FF),
    onPrimaryContainer = Color(0xFF1A1A1A),
    secondary = Color(0xFF6A66FF),
    onSecondary = Color.White,
    background = Color(0xFFFAFAFA),
    onBackground = Color(0xFF1A1A1A),
    surface = Color.White,
    onSurface = Color(0xFF1A1A1A),
    surfaceVariant = Color(0xFFF5F5F5),
    onSurfaceVariant = Color(0xFF666666),
    outline = Color(0xFFE0E0E0),
    error = Color(0xFFD32F2F),
    onError = Color.White
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val isDarkMode = SessionCache.isDarkMode()
    val colorScheme = if (isDarkMode) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = MaterialTheme.shapes.copy(
            small = RoundedCornerShape(8.dp),
            medium = RoundedCornerShape(12.dp),
            large = RoundedCornerShape(16.dp)
        )
    ) {
        content()
    }
}

@Composable
fun getColorsTheme(): DarkModeColors {
    val isDarkMode = SessionCache.isDarkMode()

    val purple = Color(0xFF6A66FF)
    val colorExpenseItem = if (isDarkMode) Color(0xFF111111) else Color(0xFFF1F1F1)
    val colorBackground = if (isDarkMode) Color(0xFF000000) else Color.White
    val textColor = if (isDarkMode) Color.White else Color.Black
    val addIconColor = if (isDarkMode) purple else Color.Black
    val colorArrowRound = if (isDarkMode) Color(0xFF333333) else Color.Gray.copy(alpha = 0.2f)

    return DarkModeColors(
        purple = purple,
        colorExpenseItem = colorExpenseItem,
        colorBackground = colorBackground,
        textColor = textColor,
        addIconColor = addIconColor,
        colorArrowRound = colorArrowRound
    )
}

data class DarkModeColors(
    val purple: Color,
    val colorExpenseItem: Color,
    val colorBackground: Color,
    val textColor: Color,
    val addIconColor: Color,
    val colorArrowRound: Color
)
