package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val LocalReadingZoomScale = compositionLocalOf { 1.0f }

private val EmeraldLightColorScheme = lightColorScheme(
    primary = EmeraldDeep,
    onPrimary = Color.White,
    primaryContainer = SageSoft,
    onPrimaryContainer = EmeraldDeep,
    secondary = AmberApothecary,
    onSecondary = Color.White,
    secondaryContainer = AmberWarmContainer,
    onSecondaryContainer = AmberDeepInk,
    tertiary = SageMuted,
    onTertiary = Color.White,
    background = ParchmentBackground,
    onBackground = InkDark,
    surface = WarmWhite,
    onSurface = InkDark,
    surfaceVariant = HerbalCardSurface,
    onSurfaceVariant = InkMuted,
    surfaceContainerLow = ParchmentSurface,
    surfaceContainer = HerbalCardSurface,
    outline = ClayOutline,
    outlineVariant = Color(0xFFE6DFD3),
    error = WorseCoral,
    onError = Color.White
)

private val SaffronLightColorScheme = lightColorScheme(
    primary = SaffronPrimary,
    onPrimary = Color.White,
    primaryContainer = SaffronContainer,
    onPrimaryContainer = Color(0xFF4A1B08),
    secondary = SaffronForest,
    onSecondary = Color.White,
    secondaryContainer = SaffronForestContainer,
    onSecondaryContainer = Color(0xFF0E382D),
    tertiary = Color(0xFF6B5344),
    onTertiary = Color.White,
    background = SandalBackground,
    onBackground = Color(0xFF261912),
    surface = SandalSurface,
    onSurface = Color(0xFF261912),
    surfaceVariant = SandalVariant,
    onSurfaceVariant = Color(0xFF5D483B),
    surfaceContainerLow = Color(0xFFF8EFE4),
    surfaceContainer = SandalVariant,
    outline = SandalOutline,
    outlineVariant = Color(0xFFEBDDD0),
    error = WorseCoral,
    onError = Color.White
)

private val TealLightColorScheme = lightColorScheme(
    primary = TealPrimary,
    onPrimary = Color.White,
    primaryContainer = TealContainer,
    onPrimaryContainer = Color(0xFF062A34),
    secondary = TealAmber,
    onSecondary = Color.White,
    secondaryContainer = TealAmberContainer,
    onSecondaryContainer = Color(0xFF3E2906),
    tertiary = Color(0xFF3D6872),
    onTertiary = Color.White,
    background = EucalyptusBg,
    onBackground = Color(0xFF102329),
    surface = EucalyptusSurface,
    onSurface = Color(0xFF102329),
    surfaceVariant = EucalyptusVariant,
    onSurfaceVariant = Color(0xFF425B63),
    surfaceContainerLow = Color(0xFFEDF4F6),
    surfaceContainer = EucalyptusVariant,
    outline = EucalyptusOutline,
    outlineVariant = Color(0xFFD9E5E8),
    error = WorseCoral,
    onError = Color.White
)

private val NightDarkColorScheme = darkColorScheme(
    primary = SageLuminous,
    onPrimary = Color(0xFF0A291F),
    primaryContainer = EmeraldDarkContainer,
    onPrimaryContainer = SageLuminous,
    secondary = AmberLuminous,
    onSecondary = Color(0xFF331D04),
    secondaryContainer = AmberDarkContainer,
    onSecondaryContainer = AmberWarmContainer,
    tertiary = Color(0xFF9AC9B5),
    onTertiary = Color(0xFF103025),
    background = NightBackground,
    onBackground = NightInk,
    surface = NightSurface,
    onSurface = NightInk,
    surfaceVariant = NightCardSurface,
    onSurfaceVariant = NightInkMuted,
    outline = NightOutline,
    outlineVariant = Color(0xFF263B32),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

val ShifaShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ShifaHomeoTheme(
    palette: AppThemePalette = AppThemePalette.EMERALD,
    useUrduNastaliq: Boolean = false,
    textZoomScale: Float = 1.0f,
    content: @Composable () -> Unit,
) {
    val colorScheme = when (palette) {
        AppThemePalette.EMERALD -> EmeraldLightColorScheme
        AppThemePalette.SAFFRON -> SaffronLightColorScheme
        AppThemePalette.TEAL -> TealLightColorScheme
        AppThemePalette.NIGHT -> NightDarkColorScheme
    }

    CompositionLocalProvider(LocalReadingZoomScale provides textZoomScale.coerceIn(0.85f, 1.80f)) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = scaledTypography(useUrduNastaliq, textZoomScale),
            shapes = ShifaShapes,
            content = content
        )
    }
}
