package com.tushar.streamly.view.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tushar.streamly.R
import com.tushar.streamly.misc.helpers.SafeArea
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectTapGestures
import com.tushar.streamly.misc.helpers.GetFont
import com.tushar.streamly.ui.theme.LightPrimaryColor
import com.tushar.streamly.view.widgets.StreamlyTextField

@Composable
fun LoginScreen() {
    val focusManager = LocalFocusManager.current

    val username = remember { mutableStateOf("") }
    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val confirmPassword = remember { mutableStateOf("") }

    SafeArea {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 40.dp)
                .background(LightPrimaryColor)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = {
                        focusManager.clearFocus()
                    })
                },
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                modifier = Modifier.size(130.dp),
                painter = painterResource(R.drawable.appicon),
                contentDescription = "App icon"
            )
            Text(
                "Create a new Account",
                fontFamily = GetFont("Josefin Sans"),
                fontSize = 24.sp,
                modifier = Modifier.padding(top = 10.dp)
            )
            Spacer(modifier = Modifier.height(30.dp))

            StreamlyTextField(
                value = username.value,
                onValueChange = { username.value = it },
                placeholderText = "Create a username..."
            )
            MySpacer()
            StreamlyTextField(
                value = email.value,
                onValueChange = { email.value = it },
                placeholderText = "Enter your email address.."
            )
            MySpacer()

            StreamlyTextField(
                value = password.value,
                onValueChange = { password.value = it },
                placeholderText = "Create a password.."
            )
            MySpacer()

            StreamlyTextField(
                value = confirmPassword.value,
                onValueChange = { confirmPassword.value = it },
                placeholderText = "Confirm password.."
            )
        }
    }
}


@Composable
fun MySpacer() {
    Spacer(modifier = Modifier.height(20.dp))
}
