package com.aimicor.navcompose.typesafe

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

interface DynamicColorScheme {
    @Composable
    operator fun invoke (darkTheme: Boolean): ColorScheme?
}