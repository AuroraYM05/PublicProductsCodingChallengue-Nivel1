package com.aurora03.publicproductcodingchallengecompose.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    //Es para el fondo general de la pantalla
    background = backgroundDark,

    //Tarjetas y contenedores
    surface = surfaceDark,

    //Elementos destacados e iconos principales
    primary = primaryDark,

    //Detalles secundarios
    secondary = secondaryDark,

    //Es para iconos y elementos secundarios
    onSecondary = accentDark,

    //Iconos secundarios
    onBackground = onBackgroundDark,

    //Etiquetas y descripciones secundarias
    onSurfaceVariant = onSurfaceVariantDark,

    //Divisores y bordes
    outline = outlineDark
)

private val LightColorScheme = lightColorScheme(
    //Es para el fondo general de la pantalla
    background = backgroundLight,

    //Tarjetas y contenedores
    surface = surfaceLight,

    //Elementos destacados e iconos principales
    primary = primaryLight,

    //Detalles secundarios
    secondary = secondaryLight,

    //Es para iconos y elementos secundarios
    onSecondary = accentLight,

    //Iconos secundarios
    onBackground = onBackgroundLight,

    //Etiquetas y descripciones secundarias
    onSurfaceVariant = onSurfaceVariantLight,

    //Divisores y bordes
    outline = outlineLight
)

@Composable
fun PublicProductCodingChallengeComposeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}