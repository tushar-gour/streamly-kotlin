package com.tushar.streamly.misc.helpers

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@Composable
fun SetSystemBarColor(color: Color) {
    val systemUiController = rememberSystemUiController()
    val isDarkTheme = isSystemInDarkTheme()

    systemUiController.setSystemBarsColor(
        color = color,
        darkIcons = !isDarkTheme
    )
}
