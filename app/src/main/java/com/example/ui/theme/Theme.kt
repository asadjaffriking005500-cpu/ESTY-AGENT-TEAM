package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val EmpireDarkColorScheme = darkColorScheme(
    primary = EmpirePurple,
    onPrimary = Color.White,
    primaryContainer = EmpirePurpleDeep,
    onPrimaryContainer = EmpirePurpleBright,
    secondary = EmpireGold,
    onSecondary = NavyVoid,
    secondaryContainer = EmpireGoldTint,
    onSecondaryContainer = EmpireGold,
    tertiary = EmpireCyan,
    onTertiary = NavyVoid,
    background = NavyVoid,
    onBackground = TextPrimary,
    surface = NavySurface,
    onSurface = TextPrimary,
    surfaceVariant = NavyElevated,
    onSurfaceVariant = TextSecondary,
    outline = NavyCardBorder,
    outlineVariant = NavyHighlight,
    error = EmpireCoral,
    onError = NavyVoid
)

val EmpireShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(26.dp)
)

@Composable
fun EtsyEmpireTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EmpireDarkColorScheme,
        typography = EmpireTypography,
        shapes = EmpireShapes,
        content = content
    )
}
