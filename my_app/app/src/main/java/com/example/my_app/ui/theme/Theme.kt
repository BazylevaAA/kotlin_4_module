package com.example.my_app.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = rb_light_primary,
    onPrimary = rb_light_onPrimary,
    secondary = rb_light_secondary,
    onSecondary = rb_light_onSecondary,
    background = rb_light_background,
    onBackground = rb_light_onBackground,
    surface = rb_light_surface,
    onSurface = rb_light_onSurface,
    surfaceVariant = rb_light_surfaceVariant,
    onSurfaceVariant = rb_light_onSurfaceVariant
)

@Composable
fun My_appTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}

object RedBullCardStyle {
    val colors
        @Composable get() = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        )

    val border
        @Composable get() = BorderStroke(
            width = 2.dp,
            color = Color.White
        )
}

@Composable
fun RedBullBackground(content: @Composable () -> Unit) {
    val gradient = Brush.verticalGradient(
        colors = listOf(
            rb_light_secondary,
            rb_light_primary,
            rb_light_surface
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
    ) {
        content()
    }
}
