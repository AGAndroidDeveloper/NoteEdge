package com.noteedge.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class NoteEdgeExtendedColors(

    // Brand
    val brandPrimary: Color,
    val brandSecondary: Color,
    val brandContainer: Color,

    // Recording
    val recording: Color,
    val recordingContainer: Color,
    val paused: Color,
    val pausedContainer: Color,

    // Audio waveform
    val waveform: Color,
    val waveformInactive: Color,

    // Semantic states
    val success: Color,
    val successContainer: Color,
    val warning: Color,
    val warningContainer: Color,
    val info: Color,
    val infoContainer: Color,

    // UI elements
    val divider: Color,
    val disabled: Color,
    val overlay: Color
)

internal val LightExtendedColors = NoteEdgeExtendedColors(

    brandPrimary = Color(0xFF4B44D6),
    brandSecondary = Color(0xFF625BF6),
    brandContainer = Color(0xFF625BF6).copy(alpha = 0.12f),

    recording = Color(0xFFDC2626),
    recordingContainer = Color(0xFFFEE2E2),

    paused = Color(0xFFB45309),
    pausedContainer = Color(0xFFFEF3C7),

    waveform = Color(0xFF2F7EE0),
    waveformInactive = Color(0xFFD1D5DB),

    success = Color(0xFF15803D),
    successContainer = Color(0xFFDCFCE7),

    warning = Color(0xFFB45309),
    warningContainer = Color(0xFFFEF3C7),

    info = Color(0xFF2563EB),
    infoContainer = Color(0xFFDBEAFE),

    divider = Color(0xFF14161F).copy(alpha = 0.12f),
    disabled = Color(0xFF9CA3AF),
    overlay = Color.Black.copy(alpha = 0.40f)
)

internal val DarkExtendedColors = NoteEdgeExtendedColors(

    brandPrimary = Color(0xFFC9C5FF),
    brandSecondary = Color(0xFF8B84FF),
    brandContainer = Color(0xFF8B84FF).copy(alpha = 0.18f),

    recording = Color(0xFFF87171),
    recordingContainer = Color(0xFF450A0A),

    paused = Color(0xFFFBBF24),
    pausedContainer = Color(0xFF451A03),

    waveform = Color(0xFF6FB5FF),
    waveformInactive = Color(0xFF374151),

    success = Color(0xFF4ADE80),
    successContainer = Color(0xFF052E16),

    warning = Color(0xFFFBBF24),
    warningContainer = Color(0xFF451A03),

    info = Color(0xFF60A5FA),
    infoContainer = Color(0xFF172554),

    divider = Color.White.copy(alpha = 0.10f),
    disabled = Color(0xFF6B7280),
    overlay = Color.Black.copy(alpha = 0.60f)
)

internal val LocalNoteEdgeExtendedColors =
    staticCompositionLocalOf { LightExtendedColors }
