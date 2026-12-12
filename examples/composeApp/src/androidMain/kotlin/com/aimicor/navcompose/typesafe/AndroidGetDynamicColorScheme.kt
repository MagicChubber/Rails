package com.aimicor.navcompose.typesafe

import android.os.Build
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

private class AndroidGetDynamicColorScheme : GetDynamicColorScheme {
    @Composable
    override fun invoke(darkTheme: Boolean): ColorScheme? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
            LocalContext.current.let { context ->
                if (darkTheme) dynamicDarkColorScheme(context)
                else dynamicLightColorScheme(context)
            }
        else null
}

val androidDependencies = module {
    singleOf(::AndroidGetDynamicColorScheme) { bind<GetDynamicColorScheme>() }
}
