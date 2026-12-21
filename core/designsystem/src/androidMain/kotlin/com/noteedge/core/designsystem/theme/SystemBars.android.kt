package com.noteedge.core.designsystem.theme

import android.graphics.Color
import android.os.Build
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Composable
internal actual fun SystemBars(
    isDarkTheme: Boolean
) {
    if (LocalInspectionMode.current) return

    val activity = LocalActivity.current ?: return
    val view = LocalView.current
    val window = activity.window

    SideEffect {
        val controller = WindowCompat.getInsetsController(
            window,
            view
        )

        // Status bar icons
        controller.isAppearanceLightStatusBars =
            !isDarkTheme

        // Navigation bar icons
        controller.isAppearanceLightNavigationBars =
            !isDarkTheme

        // Navigation bar contrast on older Android versions
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            @Suppress("DEPRECATION")
            window.navigationBarColor = when {
                Build.VERSION.SDK_INT < Build.VERSION_CODES.O ->
                    Color.BLACK

                isDarkTheme ->
                    Color.BLACK

                else ->
                    Color.WHITE
            }
        }
    }
}