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
        try {
            val systemInfo = WhisperNative.getSystemInfo()

            Log.d(
                "NoteEdgeWhisper",
                "================================"
            )

            Log.d(
                "NoteEdgeWhisper",
                "Whisper native library loaded"
            )

            Log.d(
                "NoteEdgeWhisper",
                systemInfo
            )

            Log.d(
                "NoteEdgeWhisper",
                "================================"
            )

        } catch (error: LinkageError) {

            Log.e(
                "NoteEdgeWhisper",
                "Whisper native integration failed",
                error
            )
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}