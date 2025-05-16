package com.tushar.streamly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.tushar.streamly.misc.helpers.SetSystemBarColor
import com.tushar.streamly.view.transition.SplashScreen
import com.tushar.streamly.ui.theme.LightPrimaryColor
import com.tushar.streamly.ui.theme.StreamlyTheme
import com.tushar.streamly.view.auth.LoginScreen
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            StreamlyTheme {
                var showSplash by remember { mutableStateOf(true) }

                LaunchedEffect(Unit) {
                    delay(2000)
                    showSplash = false
                }

                Crossfade(targetState = showSplash) { isSplash ->
                    if (isSplash) {
                        SplashScreen()
                    } else {
                        SetSystemBarColor(LightPrimaryColor)
                        LoginScreen()
                    }
                }
            }
        }
    }
}
