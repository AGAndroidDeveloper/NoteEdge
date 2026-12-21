package com.noteedge.app.di


import org.koin.core.module.Module
import org.koin.dsl.module

internal actual fun platformModule(): Module = module {

    // Android-specific dependencies

    // DataStore
    // Room Database
    // Audio Recorder
    // Whisper JNI Engine
}