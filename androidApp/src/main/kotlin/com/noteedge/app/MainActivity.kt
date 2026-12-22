package com.noteedge.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import android.content.pm.ApplicationInfo
import android.util.Log
import com.noteedge.app.whisper.WhisperNative
import android.os.SystemClock
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.File
import com.noteedge.app.whisper.AudioUtils

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        if (applicationInfo.flags and
            ApplicationInfo.FLAG_DEBUGGABLE != 0
        ) {
            testWhisperNative()
        }

        setContent {
            App()
        }
    }

    private fun testWhisperNative() {

        lifecycleScope.launch(Dispatchers.IO) {

            try {

                val tag = "NoteEdgeWhisper"

                val modelFile = File(
                    filesDir,
                    "models/ggml-tiny.en.bin"
                )

                if (!modelFile.isFile) {

                    Log.e(tag, "Model file not found")

                    return@launch
                }

                Log.d(tag, "========== START ==========")

                val audioData = AudioUtils.loadPcmFromAssets(
                    context = applicationContext,
                    fileName = "audio/jfk.pcm"
                )

                val duration =
                    AudioUtils.getDurationSeconds(audioData)

                Log.d(tag, "Audio samples: ${audioData.size}")

                Log.d(tag, "Audio duration: $duration seconds")

                val startTime = SystemClock.elapsedRealtime()

                val result = WhisperNative.transcribe(
                    modelPath = modelFile.absolutePath,
                    audioData = audioData
                )

                val totalTime =
                    SystemClock.elapsedRealtime() - startTime

                val transcript = result
                    ?.decodeToString()
                    ?.trim()

                if (transcript.isNullOrBlank()) {

                    Log.e(tag, "No transcription result")

                    return@launch
                }

                val realTimeFactor =
                    totalTime / (duration * 1000.0)

                Log.d(tag, "TRANSCRIPTION SUCCESSFUL")

                Log.d(tag, "Transcript: $transcript")

                Log.d(tag, "Total processing: $totalTime ms")

                Log.d(tag, "Real-time factor: $realTimeFactor")

                Log.d(tag, "=========== END ===========")

            } catch (e: Exception) {

                Log.e(
                    "NoteEdgeWhisper",
                    "Transcription exception",
                    e
                )

            } catch (e: LinkageError) {

                Log.e(
                    "NoteEdgeWhisper",
                    "JNI linking failed",
                    e
                )
            }
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}