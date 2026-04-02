package com.example.myfirtsapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val LightColors = lightColorScheme(
    primary = Color(0xFF1E6B66),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD4F1EE),
    onPrimaryContainer = Color(0xFF08201E),
    secondary = Color(0xFFC26A42),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFE0D1),
    onSecondaryContainer = Color(0xFF321308),
    tertiary = Color(0xFF5562A6),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE0E3FF),
    onTertiaryContainer = Color(0xFF131B4F),
    background = Color(0xFFF6F2EA),
    onBackground = Color(0xFF181611),
    surface = Color(0xFFFFFBF6),
    onSurface = Color(0xFF181611),
    surfaceVariant = Color(0xFFE6E0D5),
    onSurfaceVariant = Color(0xFF4B473F),
    outline = Color(0xFF7C766D),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF83D7CF),
    onPrimary = Color(0xFF003733),
    primaryContainer = Color(0xFF00504A),
    onPrimaryContainer = Color(0xFFD4F1EE),
    secondary = Color(0xFFFFB593),
    onSecondary = Color(0xFF552108),
    secondaryContainer = Color(0xFF743414),
    onSecondaryContainer = Color(0xFFFFE0D1),
    tertiary = Color(0xFFB9C1FF),
    onTertiary = Color(0xFF222D63),
    tertiaryContainer = Color(0xFF3C467C),
    onTertiaryContainer = Color(0xFFE0E3FF),
    background = Color(0xFF111410),
    onBackground = Color(0xFFE9E2D8),
    surface = Color(0xFF181C17),
    onSurface = Color(0xFFE9E2D8),
    surfaceVariant = Color(0xFF4B473F),
    onSurfaceVariant = Color(0xFFCEC7BC),
    outline = Color(0xFF979084),
)

private val AppTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 48.sp,
        lineHeight = 52.sp,
    ),
    displayMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 38.sp,
        lineHeight = 42.sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 38.sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
)

private val AppShapes = Shapes(
    extraSmall = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
    small = androidx.compose.foundation.shape.RoundedCornerShape(18.dp),
    medium = androidx.compose.foundation.shape.RoundedCornerShape(24.dp),
    large = androidx.compose.foundation.shape.RoundedCornerShape(32.dp),
    extraLarge = androidx.compose.foundation.shape.RoundedCornerShape(40.dp),
)

@Composable
fun BookshelfTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content,
    )
}
