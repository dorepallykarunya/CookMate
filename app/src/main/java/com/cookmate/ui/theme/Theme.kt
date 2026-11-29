package com.cookmate.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Restored CookMate Color Tokens (used across CookMateScreens, TopBar, CookingFlow, & RecipeExplore)
val CreamBackground = Color(0xFFFFFBF7)
val PrimaryOrange = Color(0xFFD84315)
val DarkText = Color(0xFF1A1614)
val CardWhite = Color(0xFFFFFFFF)
val RoboBlue = Color(0xFF1E88E5)

// Supporting Dark Mode & M3 Tokens
val PrimaryOrangeDark = Color(0xFFFF8A65)
val DarkTextSecondary = Color(0xFF53443C)
val DarkKitchenBackground = Color(0xFF181412)
val DarkSurfaceVariant = Color(0xFF2B2420)
val LightText = Color(0xFFF5EFEA)
val LightTextSecondary = Color(0xFFD6C3B8)

private val CookMateLightColors = lightColorScheme(
    primary = PrimaryOrange,
    onPrimary = Color.White,
    secondary = RoboBlue,
    onSecondary = Color.White,
    background = CreamBackground,
    onBackground = DarkText,
    surface = CardWhite,
    onSurface = DarkText,
    surfaceVariant = Color(0xFFF5ECE4),
    onSurfaceVariant = DarkTextSecondary
)

private val CookMateDarkColors = darkColorScheme(
    primary = PrimaryOrangeDark,
    onPrimary = Color(0xFF3E1000),
    secondary = RoboBlue,
    onSecondary = Color.White,
    background = DarkKitchenBackground,
    onBackground = LightText,
    surface = DarkSurfaceVariant,
    onSurface = LightText,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = LightTextSecondary
)

val CookMateTypography = Typography(
    headlineSmall = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        color = DarkText
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 26.sp,
        color = DarkText
    ),
    labelLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        letterSpacing = 0.5.sp,
        color = DarkText
    )
)

@Composable
fun CookMateTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) CookMateDarkColors else CookMateLightColors
    MaterialTheme(
        colorScheme = colors,
        typography = CookMateTypography,
        content = content
    )
}