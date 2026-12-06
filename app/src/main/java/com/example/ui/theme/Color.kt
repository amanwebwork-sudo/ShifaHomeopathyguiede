package com.example.ui.theme

import androidx.compose.ui.graphics.Color

enum class AppThemePalette(
    val titleEn: String,
    val titleUrdu: String,
    val previewPrimary: Color,
    val previewAccent: Color
) {
    EMERALD(
        titleEn = "Emerald",
        titleUrdu = "زمرد سبز",
        previewPrimary = Color(0xFF1B4D3E),
        previewAccent = Color(0xFFB56E2A)
    ),
    SAFFRON(
        titleEn = "Saffron",
        titleUrdu = "زعفرانی",
        previewPrimary = Color(0xFF8C3B19),
        previewAccent = Color(0xFF286655)
    ),
    TEAL(
        titleEn = "Eucalyptus",
        titleUrdu = "نیلگوں",
        previewPrimary = Color(0xFF0F4C5C),
        previewAccent = Color(0xFFB07D2B)
    ),
    NIGHT(
        titleEn = "Night Dark",
        titleUrdu = "شب تاریک",
        previewPrimary = Color(0xFF15241E),
        previewAccent = Color(0xFF8FD3B6)
    )
}

// 1. Emerald Botanical Apothecary
val EmeraldDeep = Color(0xFF1B4D3E)
val SageSoft = Color(0xFFD5E8DF)
val SageMuted = Color(0xFF4F6F63)
val AmberApothecary = Color(0xFFB56E2A)
val AmberWarmContainer = Color(0xFFF9E6CE)
val AmberDeepInk = Color(0xFF472506)
val ParchmentBackground = Color(0xFFFAF7F0)
val ParchmentSurface = Color(0xFFF3EEE3)
val HerbalCardSurface = Color(0xFFEDF4F0)
val WarmWhite = Color(0xFFFFFDF9)
val ClayOutline = Color(0xFFD7CEC0)
val InkDark = Color(0xFF17231E)
val InkMuted = Color(0xFF4B5C54)

// 2. Saffron & Sandalwood
val SaffronPrimary = Color(0xFF8C3B19)
val SaffronContainer = Color(0xFFFADBC8)
val SaffronForest = Color(0xFF286655)
val SaffronForestContainer = Color(0xFFD5ECE5)
val SandalBackground = Color(0xFFFCF8F2)
val SandalSurface = Color(0xFFFFFCF7)
val SandalVariant = Color(0xFFF6ECE2)
val SandalOutline = Color(0xFFDCCBC0)

// 3. Eucalyptus Teal
val TealPrimary = Color(0xFF0F4C5C)
val TealContainer = Color(0xFFCFE8EE)
val TealAmber = Color(0xFF9E6D1F)
val TealAmberContainer = Color(0xFFF7E7C8)
val EucalyptusBg = Color(0xFFF5F9FA)
val EucalyptusSurface = Color(0xFFFFFFFF)
val EucalyptusVariant = Color(0xFFE7F0F2)
val EucalyptusOutline = Color(0xFFC8D7DB)

// 4. Night Apothecary Dark Palette
val NightBackground = Color(0xFF0E1814)
val NightSurface = Color(0xFF15241E)
val NightCardSurface = Color(0xFF1D3129)
val SageLuminous = Color(0xFF8FD3B6)
val EmeraldDarkContainer = Color(0xFF1E4A3B)
val AmberLuminous = Color(0xFFE6B16A)
val AmberDarkContainer = Color(0xFF4F3212)
val NightInk = Color(0xFFEBF2EE)
val NightInkMuted = Color(0xFFAEC0B7)
val NightOutline = Color(0xFF334A40)

// Semantic Accents
val BetterGreen = Color(0xFF2E7D57)
val BetterGreenBg = Color(0xFFE4F4EB)
val WorseCoral = Color(0xFFB84A39)
val WorseCoralBg = Color(0xFFFBE9E6)
