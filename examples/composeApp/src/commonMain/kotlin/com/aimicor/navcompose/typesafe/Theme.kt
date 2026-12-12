package com.aimicor.navcompose.typesafe

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import org.koin.compose.koinInject

@Composable
fun DarkAndLightTheme(
    isDark: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    getDynamicColorScheme: GetDynamicColorScheme = koinInject(),
    dynamicColorScheme: ColorScheme? =
        if (dynamicColor) getDynamicColorScheme(isDark)
        else null,
    content: @Composable () -> Unit
) = MaterialTheme(
    colorScheme = dynamicColorScheme
        ?: if (isDark) darkColorScheme()
        else lightColorScheme(),
    content = content
)
