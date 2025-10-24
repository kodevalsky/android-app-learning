package com.example.myapplication.ui.theme

import android.app.Activity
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

// These ones are actually being used, shame the Color.kt file is pretty much garbage now...
private val DarkColorScheme = darkColorScheme(
    background = Color(0xFFB77466),
    primary = Color(0xFFFFE1AF),
    secondary = Color(0xFFE2B59A),
    tertiary = Color(0xFF957C62),
)

// Much wow, responsive design with the same colors for the light and dark mode (this is hell)
// And also no code reusing... well, hello from the beginner side of software development
private val LightColorScheme = lightColorScheme(
    background = Color(0xFFB77466),
    primary = Color(0xFFFFE1AF),
    secondary = Color(0xFFE2B59A),
    tertiary = Color(0xFF957C62),


    /* Other default colors to override
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun MyApplicationTheme(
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