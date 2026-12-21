package com.noteedge.app.di


import org.koin.core.module.Module
import org.koin.dsl.module

internal actual fun platformModule(): Module = module {

    // iOS-specific dependencies

    // DataStore
    // Room Database
    // AVAudioRecorder
    // Whisper Native Engine
}