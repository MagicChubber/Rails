package com.aimicor.navcompose.typesafe

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

class DefaultDynamicColorScheme : DynamicColorScheme {
    @Composable
    override fun invoke(darkTheme: Boolean): ColorScheme? = null
}