package com.tushar.streamly.misc.helpers

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import com.tushar.streamly.R

fun GetFont(fontName: String): FontFamily {
    return FontFamily(
        Font(
            googleFont = GoogleFont(fontName),
            fontProvider = GoogleFont.Provider(
                providerAuthority = "com.google.android.gms.fonts",
                providerPackage = "com.google.android.gms",
                certificates = R.array.com_google_android_gms_fonts_certs
            )
        )
    )
}