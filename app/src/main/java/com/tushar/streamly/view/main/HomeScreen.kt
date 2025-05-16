package com.tushar.streamly.view.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tushar.streamly.R
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.tushar.streamly.misc.helpers.GetFont
import com.tushar.streamly.ui.theme.LightPrimaryColor

@Composable
fun HomeScreen() {
    Scaffold { innerPadding ->
        Column (
            modifier = Modifier.padding(innerPadding)
        ) {
            Box (
                modifier = Modifier.fillMaxWidth()
                    .height(40.dp)
                    .background(LightPrimaryColor)
            ) {
                Row (
                    horizontalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.appicon),
                        contentDescription = "App Logo",
                        modifier = Modifier.size(30.dp),
                        contentScale = ContentScale.Fit
                    )
                    Spacer(
                        modifier = Modifier.width(5.dp)
                    )
                    Column {
                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )
                        Text(
                            "Streamly",
                            fontFamily = GetFont("Josefin Sans")
                        )
                    }
                }
            }
            Box (
                modifier = Modifier.fillMaxSize()
                    .background(LightPrimaryColor)
            ) {

            }
        }
    }
}