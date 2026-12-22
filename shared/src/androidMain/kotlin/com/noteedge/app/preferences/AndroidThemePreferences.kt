package com.noteedge.app.preferences

import android.content.Context

internal fun androidThemePreferences(context: Context): ThemePreferences =
    ThemePreferences(context.applicationContext.filesDir.resolve(SETTINGS_FILE).absolutePath)
