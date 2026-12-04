package com.portalpad.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val PhoneColorScheme = darkColorScheme(
    primary = PhonePrimary,
    onPrimary = Color.White,
    primaryContainer = PhonePrimaryDim,
    onPrimaryContainer = PhoneOnSurface,
    secondary = PhoneAccent,
    onSecondary = Color.White,
    secondaryContainer = PhoneSurfaceElevated,
    onSecondaryContainer = PhoneOnSurface,
    tertiary = PhoneAccentSoft,
    onTertiary = NothingBlack,
    background = PhoneBackground,
    onBackground = PhoneOnSurface,
    surface = PhoneSurface,
    onSurface = PhoneOnSurface,
    surfaceVariant = PhoneSurfaceVariant,
    onSurfaceVariant = PhoneOnSurfaceMuted,
    surfaceContainerLowest = NothingBlack,
    surfaceContainerLow = PhoneSurface,
    surfaceContainer = PhoneSurface,
    surfaceContainerHigh = PhoneSurfaceVariant,
    surfaceContainerHighest = PhoneSurfaceElevated,
    outline = NothingBorder,
    outlineVariant = NothingBorderSubtle,
    error = PhoneDanger,
    onError = Color.White,
)

private val OverlayColorScheme = darkColorScheme(
    primary = AbPrimary,
    onPrimary = Color.White,
    primaryContainer = AbPrimaryDim,
    onPrimaryContainer = AbOnSurface,
    secondary = AbAccent,
    onSecondary = Color.White,
    secondaryContainer = AbSurfaceElevated,
    onSecondaryContainer = AbOnSurface,
    tertiary = AbAccentSoft,
    onTertiary = NothingBlack,
    background = AbBackground,
    onBackground = AbOnSurface,
    surface = AbSurface,
    onSurface = AbOnSurface,
    surfaceVariant = AbSurfaceVariant,
    onSurfaceVariant = AbOnSurfaceMuted,
    surfaceContainerLowest = NothingBlack,
    surfaceContainerLow = AbSurface,
    surfaceContainer = AbSurface,
    surfaceContainerHigh = AbSurfaceVariant,
    surfaceContainerHighest = AbSurfaceElevated,
    outline = NothingBorder,
    outlineVariant = NothingBorderSubtle,
    error = AbDanger,
    onError = Color.White,
)

val NothingShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun PortalPadTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    phoneTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (phoneTheme) PhoneColorScheme else OverlayColorScheme,
        typography = PortalPadTypography,
        shapes = NothingShapes,
        content = content,
    )
}
