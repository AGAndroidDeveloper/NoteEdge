package com.noteedge.app.whisper

object WhisperNative {

    init {
        System.loadLibrary("noteedge_whisper")
    }

    external fun getSystemInfo(): String

    external fun testModelLoading(
        modelPath: String
    ): Boolean

    external fun transcribe(
        modelPath: String,
        audioData: FloatArray
    ): ByteArray?
}