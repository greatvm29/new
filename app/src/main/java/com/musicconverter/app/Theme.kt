package com.musicconverter.app

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/** "Record pressing plant" palette: near-black ink, warm amber label, coral + mint accents. */
object Crate {
    val Ink = Color(0xFF101116)
    val Surface = Color(0xFF171920)
    val SurfaceHigh = Color(0xFF232630)
    val Line = Color(0xFF343845)
    val Text = Color(0xFFF4F5F8)
    val Muted = Color(0xFFA1A5B1)
    val Amber = Color(0xFF8D91E8)
    val Coral = Color(0xFFB68BE8)
    val Mint = Color(0xFF74C8C2)
    val Violet = Color(0xFF8D91E8)
    val Danger = Color(0xFFFF6B6B)

    val AccentBrush: Brush = Brush.horizontalGradient(listOf(Amber, Coral))
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val scheme = darkColorScheme(
        primary = Crate.Amber,
        onPrimary = Crate.Ink,
        secondary = Crate.Coral,
        onSecondary = Crate.Ink,
        tertiary = Crate.Mint,
        onTertiary = Crate.Ink,
        background = Crate.Ink,
        onBackground = Crate.Text,
        surface = Crate.Surface,
        onSurface = Crate.Text,
        surfaceVariant = Crate.SurfaceHigh,
        onSurfaceVariant = Crate.Muted,
        outline = Crate.Line,
        outlineVariant = Crate.Line,
        error = Crate.Danger,
        onError = Crate.Ink,
        surfaceContainer = Crate.Surface,
        surfaceContainerHigh = Crate.SurfaceHigh
    )
    MaterialTheme(colorScheme = scheme, content = content)
}
