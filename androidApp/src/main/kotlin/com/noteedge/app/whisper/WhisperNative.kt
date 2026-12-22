package com.noteedge.app.whisper

object WhisperNative {

    init {
        System.loadLibrary("noteedge_whisper")
    }

    external fun getSystemInfo(): String
}