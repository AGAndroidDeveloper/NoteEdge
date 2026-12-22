package com.noteedge.app.preferences

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.noteedge.core.designsystem.theme.ThemeMode
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import okio.Path.Companion.toPath

internal const val SETTINGS_FILE = "noteedge.preferences_pb"

internal fun decodeTheme(value: String?): ThemeMode = when (value) {
    "light" -> ThemeMode.LIGHT
    "dark" -> ThemeMode.DARK
    else -> ThemeMode.SYSTEM
}

internal fun encodeTheme(mode: ThemeMode): String = when (mode) {
    ThemeMode.LIGHT -> "light"
    ThemeMode.DARK -> "dark"
    ThemeMode.SYSTEM -> "system"
}

// One application-scoped Koin singleton per file.
internal class ThemePreferences(
    path: String,
    scope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
) {
    private val key = stringPreferencesKey("theme_mode")
    private val store = PreferenceDataStoreFactory.createWithPath(
        scope = scope,
        produceFile = { path.toPath() }
    )

    val mode = store.data.map { decodeTheme(it[key]) }.distinctUntilChanged()

    suspend fun setMode(mode: ThemeMode) {
        store.edit { it[key] = encodeTheme(mode) }
    }
}
