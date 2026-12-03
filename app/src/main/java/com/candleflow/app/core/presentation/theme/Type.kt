package com.candleflow.app.core.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import com.candleflow.app.R

val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

private val fontName = GoogleFont("Montserrat")

private val montserratFontFamily = FontFamily(
    Font(
        googleFont = fontName,
        fontProvider = provider
    )
)

private val defaults = Typography()

private fun TextStyle.withMontserrat() = copy(fontFamily = montserratFontFamily)

val Typography = Typography(
    displayLarge = defaults.displayLarge.withMontserrat(),
    displayMedium = defaults.displayMedium.withMontserrat(),
    displaySmall = defaults.displaySmall.withMontserrat(),
    headlineLarge = defaults.headlineLarge.withMontserrat(),
    headlineMedium = defaults.headlineMedium.withMontserrat(),
    headlineSmall = defaults.headlineSmall.withMontserrat(),
    titleLarge = defaults.titleLarge.withMontserrat(),
    titleMedium = defaults.titleMedium.withMontserrat(),
    titleSmall = defaults.titleSmall.withMontserrat(),
    bodyLarge = defaults.bodyLarge.withMontserrat(),
    bodyMedium = defaults.bodyMedium.withMontserrat(),
    bodySmall = defaults.bodySmall.withMontserrat(),
    labelLarge = defaults.labelLarge.withMontserrat(),
    labelMedium = defaults.labelMedium.withMontserrat(),
    labelSmall = defaults.labelSmall.withMontserrat()
)