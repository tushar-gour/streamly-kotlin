package com.tushar.streamly.view.transition

import android.annotation.SuppressLint
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tushar.streamly.R
import kotlinx.coroutines.delay
import kotlin.math.sqrt

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun SplashScreen() {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp
    val screenHeight = configuration.screenHeightDp.dp

    val diagonal = remember(screenWidth, screenHeight) {
        sqrt(screenWidth.value * screenWidth.value + screenHeight.value * screenHeight.value).dp
    }

    val circleColors = listOf(
        Color(0xFFFFB1B1),
        Color(0xFFFFBBBB),
        Color(0xFFFFC9C9),
        Color(0xFFFFD9D9),
        Color(0xFFF3F4F6)
    )

    val delays = listOf(100L, 250L, 500L, 750L, 900L)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6)),
        contentAlignment = Alignment.Center
    ) {
        circleColors.forEachIndexed { index, color ->
            var size by remember { mutableStateOf(0.dp) }

            LaunchedEffect(Unit) {
                delay(delays[index])
                animateDp(initial = 0.dp, target = diagonal * 2f, duration = 800) {
                    size = it
                }
            }

            Box(
                modifier = Modifier
                    .size(size)
                    .align(Alignment.Center)
                    .clip(RoundedCornerShape(50.dp))
                    .background(color)
            )
        }

        Image(
            painter = painterResource(id = R.drawable.streamly),
            contentDescription = "App Logo",
            modifier = Modifier.size(100.dp),
            contentScale = ContentScale.Fit
        )
    }
}

suspend fun animateDp(initial: Dp, target: Dp, duration: Int, onUpdate: (Dp) -> Unit) {
    val animatable = Animatable(initial, Dp.VectorConverter)
    animatable.animateTo(
        target,
        animationSpec = tween(durationMillis = duration, easing = FastOutSlowInEasing)
    ) {
        onUpdate(value)
    }
}
