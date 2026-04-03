package com.example.travelplanner.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Sage700,
    onPrimary = Color.White,
    primaryContainer = Sage200,
    onPrimaryContainer = Sage700,
    secondary = Accent,
    onSecondary = Color.White,
    tertiary = Sand800,
    background = Sage50,
    surface = Color.White,
    surfaceVariant = Sand100,
    onSurface = Sand800,
    onSurfaceVariant = Color(0xFF5C564D),
    outline = Sage200
)

private val DarkColors = darkColorScheme(
    primary = Sage200,
    onPrimary = Sage700,
    primaryContainer = Sage700,
    onPrimaryContainer = Sage100,
    secondary = Color(0xFF7AB8B8),
    onSecondary = Color(0xFF003333),
    background = Color(0xFF1A1F1C),
    surface = Color(0xFF222824),
    onSurface = Sage100,
    onSurfaceVariant = Sage200,
    surfaceVariant = Color(0xFF2D3530),
    outline = Color(0xFF4A554E)
)

@Composable
fun TravelPlannerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = TravelTypography,
        content = content
    )
}
