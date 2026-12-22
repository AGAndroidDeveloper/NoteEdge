package com.noteedge.app.preferences

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalInspectionMode
import com.noteedge.core.designsystem.theme.ThemeMode
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import okio.IOException
import org.koin.compose.koinInject

@Composable
internal fun PersistedTheme(
    content: @Composable (ThemeMode, (ThemeMode) -> Unit) -> Unit
) {
    if (LocalInspectionMode.current) {
        var preview by remember { mutableStateOf(ThemeMode.SYSTEM) }
        content(preview) { preview = it }
        return
    }

    val preferences = koinInject<ThemePreferences>()
    val scope = rememberCoroutineScope()
    var mode by remember { mutableStateOf<ThemeMode?>(null) }
    var retry by remember { mutableIntStateOf(0) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(preferences, retry) {
        preferences.mode.catch { cause ->
            if (cause !is IOException) throw cause
            if (mode == null) mode = ThemeMode.SYSTEM
            error = "Could not read the saved theme."
        }.collect { mode = it }
    }

    // Wait for the first value instead of briefly drawing the wrong theme.
    val current = mode ?: return
    content(current) { selection ->
        scope.launch {
            try {
                preferences.setMode(selection)
            } catch (_: IOException) {
                error = "Could not save the theme. Please select it again."
            }
        }
    }

    error?.let { message ->
        val dismiss: () -> Unit = {
            error = null
            retry += 1
        }
        AlertDialog(
            onDismissRequest = dismiss,
            text = { Text(message) },
            confirmButton = { TextButton(onClick = dismiss) { Text("OK") } }
        )
    }
}
