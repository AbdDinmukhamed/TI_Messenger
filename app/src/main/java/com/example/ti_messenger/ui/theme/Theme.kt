package com.example.ti_messenger.ui.theme

import android.app.Activity
import android.os.Build
import android.view.View
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val lightScheme = lightColorScheme(
    primary = primaryAeroPlastic,
    onPrimary = onPrimaryAeroPlastic,
    primaryContainer = primaryContainerAeroPlastic,
    onPrimaryContainer = onPrimaryContainerAeroPlastic,
    secondary = secondaryAeroPlastic,
    onSecondary = onSecondaryAeroPlastic,
    secondaryContainer = secondaryContainerAeroPlastic,
    onSecondaryContainer = onSecondaryContainerAeroPlastic,
    tertiary = tertiaryAeroPlastic,
    onTertiary = onTertiaryAeroPlastic,
    tertiaryContainer = tertiaryContainerAeroPlastic,
    onTertiaryContainer = onTertiaryContainerAeroPlastic,
    error = errorAeroPlastic,
    onError = onErrorAeroPlastic,
    errorContainer = errorContainerAeroPlastic,
    onErrorContainer = onErrorContainerAeroPlastic,
    background = backgroundAeroPlastic,
    onBackground = onBackgroundAeroPlastic,
    surface = surfaceAeroPlastic,
    onSurface = onSurfaceAeroPlastic,
    surfaceVariant = surfaceVariantAeroPlastic,
    onSurfaceVariant = onSurfaceVariantAeroPlastic,
    outline = outlineAeroPlastic,
    outlineVariant = outlineVariantAeroPlastic,
    scrim = scrimAeroPlastic,
    inverseSurface = inverseSurfaceAeroPlastic,
    inverseOnSurface = inverseOnSurfaceAeroPlastic,
    inversePrimary = inversePrimaryAeroPlastic,
    surfaceDim = surfaceDimAeroPlastic,
    surfaceBright = surfaceBrightAeroPlastic,
    surfaceContainerLowest = surfaceContainerLowestAeroPlastic,
    surfaceContainerLow = surfaceContainerLowAeroPlastic,
    surfaceContainer = surfaceContainerAeroPlastic,
    surfaceContainerHigh = surfaceContainerHighAeroPlastic,
    surfaceContainerHighest = surfaceContainerHighestAeroPlastic,
)

private val darkScheme = darkColorScheme(
    primary = primaryAeroPlasticDark,
    onPrimary = onPrimaryAeroPlasticDark,
    primaryContainer = primaryContainerAeroPlasticDark,
    onPrimaryContainer = onPrimaryContainerAeroPlasticDark,
    secondary = secondaryAeroPlasticDark,
    onSecondary = onSecondaryAeroPlasticDark,
    secondaryContainer = secondaryContainerAeroPlasticDark,
    onSecondaryContainer = onSecondaryContainerAeroPlasticDark,
    tertiary = tertiaryAeroPlasticDark,
    onTertiary = onTertiaryAeroPlasticDark,
    tertiaryContainer = tertiaryContainerAeroPlasticDark,
    onTertiaryContainer = onTertiaryContainerAeroPlasticDark,
    error = errorAeroPlasticDark,
    onError = onErrorAeroPlasticDark,
    errorContainer = errorContainerAeroPlasticDark,
    onErrorContainer = onErrorContainerAeroPlasticDark,
    background = backgroundAeroPlasticDark,
    onBackground = onBackgroundAeroPlasticDark,
    surface = surfaceAeroPlasticDark,
    onSurface = onSurfaceAeroPlasticDark,
    surfaceVariant = surfaceVariantAeroPlasticDark,
    onSurfaceVariant = onSurfaceVariantAeroPlasticDark,
    outline = outlineAeroPlasticDark,
    outlineVariant = outlineVariantAeroPlasticDark,
    scrim = scrimAeroPlasticDark,
    inverseSurface = inverseSurfaceAeroPlasticDark,
    inverseOnSurface = inverseOnSurfaceAeroPlasticDark,
    inversePrimary = inversePrimaryAeroPlasticDark,
    surfaceDim = surfaceDimAeroPlasticDark,
    surfaceBright = surfaceBrightAeroPlasticDark,
    surfaceContainerLowest = surfaceContainerLowestAeroPlasticDark,
    surfaceContainerLow = surfaceContainerLowAeroPlasticDark,
    surfaceContainer = surfaceContainerAeroPlasticDark,
    surfaceContainerHigh = surfaceContainerHighAeroPlasticDark,
    surfaceContainerHighest = surfaceContainerHighestAeroPlasticDark,
)

private val mediumContrastLightColorScheme = lightColorScheme(
    primary = primaryAeroPlasticMediumContrast,
    onPrimary = onPrimaryAeroPlasticMediumContrast,
    primaryContainer = primaryContainerAeroPlasticMediumContrast,
    onPrimaryContainer = onPrimaryContainerAeroPlasticMediumContrast,
    secondary = secondaryAeroPlasticMediumContrast,
    onSecondary = onSecondaryAeroPlasticMediumContrast,
    secondaryContainer = secondaryContainerAeroPlasticMediumContrast,
    onSecondaryContainer = onSecondaryContainerAeroPlasticMediumContrast,
    tertiary = tertiaryAeroPlasticMediumContrast,
    onTertiary = onTertiaryAeroPlasticMediumContrast,
    tertiaryContainer = tertiaryContainerAeroPlasticMediumContrast,
    onTertiaryContainer = onTertiaryContainerAeroPlasticMediumContrast,
    error = errorAeroPlasticMediumContrast,
    onError = onErrorAeroPlasticMediumContrast,
    errorContainer = errorContainerAeroPlasticMediumContrast,
    onErrorContainer = onErrorContainerAeroPlasticMediumContrast,
    background = backgroundAeroPlasticMediumContrast,
    onBackground = onBackgroundAeroPlasticMediumContrast,
    surface = surfaceAeroPlasticMediumContrast,
    onSurface = onSurfaceAeroPlasticMediumContrast,
    surfaceVariant = surfaceVariantAeroPlasticMediumContrast,
    onSurfaceVariant = onSurfaceVariantAeroPlasticMediumContrast,
    outline = outlineAeroPlasticMediumContrast,
    outlineVariant = outlineVariantAeroPlasticMediumContrast,
    scrim = scrimAeroPlasticMediumContrast,
    inverseSurface = inverseSurfaceAeroPlasticMediumContrast,
    inverseOnSurface = inverseOnSurfaceAeroPlasticMediumContrast,
    inversePrimary = inversePrimaryAeroPlasticMediumContrast,
    surfaceDim = surfaceDimAeroPlasticMediumContrast,
    surfaceBright = surfaceBrightAeroPlasticMediumContrast,
    surfaceContainerLowest = surfaceContainerLowestAeroPlasticMediumContrast,
    surfaceContainerLow = surfaceContainerLowAeroPlasticMediumContrast,
    surfaceContainer = surfaceContainerAeroPlasticMediumContrast,
    surfaceContainerHigh = surfaceContainerHighAeroPlasticMediumContrast,
    surfaceContainerHighest = surfaceContainerHighestAeroPlasticMediumContrast,
)

private val highContrastLightColorScheme = lightColorScheme(
    primary = primaryAeroPlasticHighContrast,
    onPrimary = onPrimaryAeroPlasticHighContrast,
    primaryContainer = primaryContainerAeroPlasticHighContrast,
    onPrimaryContainer = onPrimaryContainerAeroPlasticHighContrast,
    secondary = secondaryAeroPlasticHighContrast,
    onSecondary = onSecondaryAeroPlasticHighContrast,
    secondaryContainer = secondaryContainerAeroPlasticHighContrast,
    onSecondaryContainer = onSecondaryContainerAeroPlasticHighContrast,
    tertiary = tertiaryAeroPlasticHighContrast,
    onTertiary = onTertiaryAeroPlasticHighContrast,
    tertiaryContainer = tertiaryContainerAeroPlasticHighContrast,
    onTertiaryContainer = onTertiaryContainerAeroPlasticHighContrast,
    error = errorAeroPlasticHighContrast,
    onError = onErrorAeroPlasticHighContrast,
    errorContainer = errorContainerAeroPlasticHighContrast,
    onErrorContainer = onErrorContainerAeroPlasticHighContrast,
    background = backgroundAeroPlasticHighContrast,
    onBackground = onBackgroundAeroPlasticHighContrast,
    surface = surfaceAeroPlasticHighContrast,
    onSurface = onSurfaceAeroPlasticHighContrast,
    surfaceVariant = surfaceVariantAeroPlasticHighContrast,
    onSurfaceVariant = onSurfaceVariantAeroPlasticHighContrast,
    outline = outlineAeroPlasticHighContrast,
    outlineVariant = outlineVariantAeroPlasticHighContrast,
    scrim = scrimAeroPlasticHighContrast,
    inverseSurface = inverseSurfaceAeroPlasticHighContrast,
    inverseOnSurface = inverseOnSurfaceAeroPlasticHighContrast,
    inversePrimary = inversePrimaryAeroPlasticHighContrast,
    surfaceDim = surfaceDimAeroPlasticHighContrast,
    surfaceBright = surfaceBrightAeroPlasticHighContrast,
    surfaceContainerLowest = surfaceContainerLowestAeroPlasticHighContrast,
    surfaceContainerLow = surfaceContainerLowAeroPlasticHighContrast,
    surfaceContainer = surfaceContainerAeroPlasticHighContrast,
    surfaceContainerHigh = surfaceContainerHighAeroPlasticHighContrast,
    surfaceContainerHighest = surfaceContainerHighestAeroPlasticHighContrast,
)

private val mediumContrastDarkColorScheme = darkColorScheme(
    primary = primaryAeroPlasticDarkMediumContrast,
    onPrimary = onPrimaryAeroPlasticDarkMediumContrast,
    primaryContainer = primaryContainerAeroPlasticDarkMediumContrast,
    onPrimaryContainer = onPrimaryContainerAeroPlasticDarkMediumContrast,
    secondary = secondaryAeroPlasticDarkMediumContrast,
    onSecondary = onSecondaryAeroPlasticDarkMediumContrast,
    secondaryContainer = secondaryContainerAeroPlasticDarkMediumContrast,
    onSecondaryContainer = onSecondaryContainerAeroPlasticDarkMediumContrast,
    tertiary = tertiaryAeroPlasticDarkMediumContrast,
    onTertiary = onTertiaryAeroPlasticDarkMediumContrast,
    tertiaryContainer = tertiaryContainerAeroPlasticDarkMediumContrast,
    onTertiaryContainer = onTertiaryContainerAeroPlasticDarkMediumContrast,
    error = errorAeroPlasticDarkMediumContrast,
    onError = onErrorAeroPlasticDarkMediumContrast,
    errorContainer = errorContainerAeroPlasticDarkMediumContrast,
    onErrorContainer = onErrorContainerAeroPlasticDarkMediumContrast,
    background = backgroundAeroPlasticDarkMediumContrast,
    onBackground = onBackgroundAeroPlasticDarkMediumContrast,
    surface = surfaceAeroPlasticDarkMediumContrast,
    onSurface = onSurfaceAeroPlasticDarkMediumContrast,
    surfaceVariant = surfaceVariantAeroPlasticDarkMediumContrast,
    onSurfaceVariant = onSurfaceVariantAeroPlasticDarkMediumContrast,
    outline = outlineAeroPlasticDarkMediumContrast,
    outlineVariant = outlineVariantAeroPlasticDarkMediumContrast,
    scrim = scrimAeroPlasticDarkMediumContrast,
    inverseSurface = inverseSurfaceAeroPlasticDarkMediumContrast,
    inverseOnSurface = inverseOnSurfaceAeroPlasticDarkMediumContrast,
    inversePrimary = inversePrimaryAeroPlasticDarkMediumContrast,
    surfaceDim = surfaceDimAeroPlasticDarkMediumContrast,
    surfaceBright = surfaceBrightAeroPlasticDarkMediumContrast,
    surfaceContainerLowest = surfaceContainerLowestAeroPlasticDarkMediumContrast,
    surfaceContainerLow = surfaceContainerLowAeroPlasticDarkMediumContrast,
    surfaceContainer = surfaceContainerAeroPlasticDarkMediumContrast,
    surfaceContainerHigh = surfaceContainerHighAeroPlasticDarkMediumContrast,
    surfaceContainerHighest = surfaceContainerHighestAeroPlasticDarkMediumContrast,
)

private val highContrastDarkColorScheme = darkColorScheme(
    primary = primaryAeroPlasticDarkHighContrast,
    onPrimary = onPrimaryAeroPlasticDarkHighContrast,
    primaryContainer = primaryContainerAeroPlasticDarkHighContrast,
    onPrimaryContainer = onPrimaryContainerAeroPlasticDarkHighContrast,
    secondary = secondaryAeroPlasticDarkHighContrast,
    onSecondary = onSecondaryAeroPlasticDarkHighContrast,
    secondaryContainer = secondaryContainerAeroPlasticDarkHighContrast,
    onSecondaryContainer = onSecondaryContainerAeroPlasticDarkHighContrast,
    tertiary = tertiaryAeroPlasticDarkHighContrast,
    onTertiary = onTertiaryAeroPlasticDarkHighContrast,
    tertiaryContainer = tertiaryContainerAeroPlasticDarkHighContrast,
    onTertiaryContainer = onTertiaryContainerAeroPlasticDarkHighContrast,
    error = errorAeroPlasticDarkHighContrast,
    onError = onErrorAeroPlasticDarkHighContrast,
    errorContainer = errorContainerAeroPlasticDarkHighContrast,
    onErrorContainer = onErrorContainerAeroPlasticDarkHighContrast,
    background = backgroundAeroPlasticDarkHighContrast,
    onBackground = onBackgroundAeroPlasticDarkHighContrast,
    surface = surfaceAeroPlasticDarkHighContrast,
    onSurface = onSurfaceAeroPlasticDarkHighContrast,
    surfaceVariant = surfaceVariantAeroPlasticDarkHighContrast,
    onSurfaceVariant = onSurfaceVariantAeroPlasticDarkHighContrast,
    outline = outlineAeroPlasticDarkHighContrast,
    outlineVariant = outlineVariantAeroPlasticDarkHighContrast,
    scrim = scrimAeroPlasticDarkHighContrast,
    inverseSurface = inverseSurfaceAeroPlasticDarkHighContrast,
    inverseOnSurface = inverseOnSurfaceAeroPlasticDarkHighContrast,
    inversePrimary = inversePrimaryAeroPlasticDarkHighContrast,
    surfaceDim = surfaceDimAeroPlasticDarkHighContrast,
    surfaceBright = surfaceBrightAeroPlasticDarkHighContrast,
    surfaceContainerLowest = surfaceContainerLowestAeroPlasticDarkHighContrast,
    surfaceContainerLow = surfaceContainerLowAeroPlasticDarkHighContrast,
    surfaceContainer = surfaceContainerAeroPlasticDarkHighContrast,
    surfaceContainerHigh = surfaceContainerHighAeroPlasticDarkHighContrast,
    surfaceContainerHighest = surfaceContainerHighestAeroPlasticDarkHighContrast,
)

@Immutable
data class ColorFamily(
    val color: Color,
    val onColor: Color,
    val colorContainer: Color,
    val onColorContainer: Color
)

val unspecified_scheme = ColorFamily(
    Color.Unspecified, Color.Unspecified, Color.Unspecified, Color.Unspecified
)
private fun setUpEdgeToEdge(view: View, darkTheme: Boolean) {
    val window = (view.context as Activity).window
    WindowCompat.setDecorFitsSystemWindows(window, false)
    window.statusBarColor = Color.Transparent.toArgb()
    val navigationBarColor = when {
        Build.VERSION.SDK_INT >= 29 -> Color.Transparent.toArgb()
        Build.VERSION.SDK_INT >= 26 -> Color(0xFF, 0xFF, 0xFF, 0x63).toArgb()
        // Min sdk version for this app is 24, this block is for SDK versions 24 and 25
        else -> Color(0x00, 0x00, 0x00, 0x50).toArgb()
    }
    window.navigationBarColor = navigationBarColor
    val controller = WindowCompat.getInsetsController(window, view)
    controller.isAppearanceLightStatusBars = !darkTheme
    controller.isAppearanceLightNavigationBars = !darkTheme
}
@Composable
fun TI_MessengerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable() () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> darkScheme
        else -> lightScheme
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            com.example.ti_messenger.ui.theme.setUpEdgeToEdge(view, darkTheme)
        }
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}

