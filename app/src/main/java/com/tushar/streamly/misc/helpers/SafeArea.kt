package com.tushar.streamly.misc.helpers

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.systemBars
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun SafeArea(
    content: @Composable () -> Unit
) {
    val insets = WindowInsets.safeDrawing.asPaddingValues()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(insets)
    ) {
        content()
    }
}

@Composable
fun SafeAreaWithPadding(
    content: @Composable (PaddingValues) -> Unit
) {
    val insets = WindowInsets.safeDrawing.asPaddingValues()
    content(insets)
}
