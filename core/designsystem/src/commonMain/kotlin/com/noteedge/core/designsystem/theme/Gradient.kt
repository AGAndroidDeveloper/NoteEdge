package com.noteedge.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Immutable
data class NoteEdgeGradients(
    val primary: Brush,
    val recording: Brush,
    val waveform: Brush,
    val surfaceGlow: Brush
)

internal val LightGradients = NoteEdgeGradients(

    primary = Brush.linearGradient(
        colors = listOf(
            Color(0xFF625BF6),
            Color(0xFF4B44D6)
        )
    ),

    recording = Brush.radialGradient(
        colors = listOf(
            Color(0xFF625BF6),
            Color(0xFF4B44D6)
        )
    ),

    waveform = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF2F7EE0).copy(alpha = 0.83f),
            Color(0xFF307EE0).copy(alpha = 0.74f),
            Color(0xFF317CE0).copy(alpha = 0.74f),
            Color(0xFF337BE1).copy(alpha = 0.69f)
        )
    ),

    surfaceGlow = Brush.radialGradient(
        colors = listOf(
            Color(0xFF625BF6).copy(alpha = 0.12f),
            Color.Transparent
        )
    )
)

internal val DarkGradients = NoteEdgeGradients(

    primary = Brush.linearGradient(
        colors = listOf(
            Color(0xFF8B84FF),
            Color(0xFF625BF6)
        )
    ),

    recording = Brush.radialGradient(
        colors = listOf(
            Color(0xFF8B84FF),
            Color(0xFF4B44D6)
        )
    ),

    waveform = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF6FB5FF).copy(alpha = 0.83f),
            Color(0xFF70B5FF).copy(alpha = 0.74f),
            Color(0xFF71B4FF).copy(alpha = 0.74f),
            Color(0xFF73B3FF).copy(alpha = 0.69f)
        )
    ),

    surfaceGlow = Brush.radialGradient(
        colors = listOf(
            Color(0xFF8B84FF).copy(alpha = 0.18f),
            Color.Transparent
        )
    )
)

internal val LocalNoteEdgeGradients =
    staticCompositionLocalOf { LightGradients }
