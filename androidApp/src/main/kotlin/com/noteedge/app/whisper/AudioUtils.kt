package com.noteedge.app.whisper

import android.content.Context
import java.nio.ByteBuffer
import java.nio.ByteOrder

object AudioUtils {

    private const val SAMPLE_RATE = 16000

    fun loadPcmFromAssets(
        context: Context,
        fileName: String
    ): FloatArray {

        val bytes = context.assets.open(fileName).use {
            it.readBytes()
        }

        require(bytes.isNotEmpty()) {
            "Audio file is empty"
        }

        require(bytes.size % 2 == 0) {
            "Invalid PCM16 audio"
        }

        val shortBuffer = ByteBuffer
            .wrap(bytes)
            .order(ByteOrder.LITTLE_ENDIAN)
            .asShortBuffer()

        return FloatArray(shortBuffer.remaining()) {
            shortBuffer.get().toFloat() / 32768f
        }
    }

    fun getDurationSeconds(
        audioData: FloatArray
    ): Double {
        return audioData.size.toDouble() / SAMPLE_RATE
    }
}