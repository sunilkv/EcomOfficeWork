package com.officework.ecom.presentation.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

object AppColors {
    val Primary = Color(0xFF001E7E)
    val Background = Color(0xFFFCFBFB)

    val OnSurface = Color(0xFF182137)
    val Accent = Color(0xFFDF0026)
    val Error = Accent
    val CategoryBackground = Color(0xFFEAF0FF)
    val PhotoBackground = Color.White

    val LightScheme = lightColorScheme(
        primary = Primary,
        onPrimary = Color.White,
        primaryContainer = CategoryBackground,
        onPrimaryContainer = Primary,
        secondary = Primary,
        onSecondary = Color.White,
        secondaryContainer = CategoryBackground,
        onSecondaryContainer = Primary,
        tertiary = Accent,
        onTertiary = Color.White,
        error = Error,
        onError = Color.White,
        background = Background,
        onBackground = OnSurface,
        surface = Background,
        onSurface = OnSurface,
        surfaceTint = Primary,
        surfaceVariant = CategoryBackground,
        onSurfaceVariant = Color(0xFF424D65),
        outline = Color(0xFF68758E),
    )
}
