package com.tushar.streamly.view.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.dp
import com.tushar.streamly.misc.helpers.GetFont
import com.tushar.streamly.ui.theme.LightButtonColor
import com.tushar.streamly.ui.theme.LightPrimaryColor
import com.tushar.streamly.ui.theme.LightSecondaryColor
import com.tushar.streamly.ui.theme.LightSubTextColor
import com.tushar.streamly.ui.theme.LightTextColor

@Composable
fun StreamlyTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholderText: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 15.dp)
            .height(55.dp)
            .border(
                width = 0.dp,
                brush = SolidColor(LightButtonColor),
                shape = RoundedCornerShape(7.dp)
            )
            .clip(RoundedCornerShape(7.dp))
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    placeholderText,
                    color = LightSubTextColor,
                    fontFamily = GetFont("Josefin Sans")
                )
            },
            modifier = Modifier
                .fillMaxSize()
                .background(LightSecondaryColor),
            shape = RoundedCornerShape(7.dp),
            colors = TextFieldDefaults.colors(
                focusedTextColor = LightTextColor,
                unfocusedTextColor = LightTextColor,
                focusedContainerColor = LightSecondaryColor,
                unfocusedContainerColor = LightSecondaryColor,
                focusedPlaceholderColor = LightPrimaryColor,
                unfocusedPlaceholderColor = LightPrimaryColor,
            ),
            singleLine = true
        )
    }
}
