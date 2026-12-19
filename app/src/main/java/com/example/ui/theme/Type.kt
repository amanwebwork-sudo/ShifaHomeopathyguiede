package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val CormorantDisplayFamily = FontFamily(
    Font(R.font.cormorant_garamond, FontWeight.Normal),
    Font(R.font.cormorant_garamond, FontWeight.SemiBold),
    Font(R.font.cormorant_garamond, FontWeight.Bold)
)

val JakartaSansFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val NotoNastaliqUrduFamily = FontFamily(
    Font(R.font.noto_nastaliq_urdu, FontWeight.Normal),
    Font(R.font.noto_nastaliq_urdu, FontWeight.Bold)
)

val NotoNaskhArabicFamily = FontFamily(
    Font(R.font.noto_naskh_arabic, FontWeight.Normal),
    Font(R.font.noto_naskh_arabic, FontWeight.Bold)
)

val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = CormorantDisplayFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 34.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.5).sp
    ),
    headlineLarge = TextStyle(
        fontFamily = CormorantDisplayFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.25).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = CormorantDisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 30.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = CormorantDisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    titleLarge = TextStyle(
        fontFamily = JakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontFamily = JakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    titleSmall = TextStyle(
        fontFamily = JakartaSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = JakartaSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = JakartaSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodySmall = TextStyle(
        fontFamily = JakartaSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelLarge = TextStyle(
        fontFamily = JakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = JakartaSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelSmall = TextStyle(
        fontFamily = JakartaSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp
    )
)

// Generous lineHeight prevents Nastaliq vertical ascender/descender clipping
val UrduTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 48.sp
    ),
    headlineLarge = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 42.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 36.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 17.sp,
        lineHeight = 31.sp
    ),
    titleLarge = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 29.sp
    ),
    titleMedium = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
        lineHeight = 27.sp
    ),
    titleSmall = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp,
        lineHeight = 24.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 28.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 26.sp
    ),
    bodySmall = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 22.sp
    ),
    labelLarge = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        lineHeight = 22.sp
    ),
    labelMedium = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 20.sp
    ),
    labelSmall = TextStyle(
        fontFamily = NotoNastaliqUrduFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 18.sp
    )
)

private fun TextStyle.scaleBy(factor: Float): TextStyle = copy(
    fontSize = (fontSize.value * factor).sp,
    lineHeight = (lineHeight.value * factor).sp
)

fun scaledTypography(useUrduNastaliq: Boolean, zoomScale: Float): Typography {
    val base = if (useUrduNastaliq) UrduTypography else Typography
    val clamped = zoomScale.coerceIn(0.85f, 1.80f)
    if (clamped == 1.0f) return base
    val compactFactor = clamped.coerceIn(0.90f, 1.15f)
    return base.copy(
        displayLarge = base.displayLarge.scaleBy(clamped),
        headlineLarge = base.headlineLarge.scaleBy(clamped),
        headlineMedium = base.headlineMedium.scaleBy(clamped),
        headlineSmall = base.headlineSmall.scaleBy(clamped),
        titleLarge = base.titleLarge.scaleBy(clamped),
        titleMedium = base.titleMedium.scaleBy(clamped),
        titleSmall = base.titleSmall.scaleBy(clamped),
        bodyLarge = base.bodyLarge.scaleBy(clamped),
        bodyMedium = base.bodyMedium.scaleBy(clamped),
        bodySmall = base.bodySmall.scaleBy(clamped),
        labelLarge = base.labelLarge.scaleBy(clamped.coerceAtMost(1.35f)),
        labelMedium = base.labelMedium.scaleBy(clamped.coerceAtMost(1.30f)),
        labelSmall = base.labelSmall.scaleBy(compactFactor)
    )
}
