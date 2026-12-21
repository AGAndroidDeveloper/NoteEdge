
package com.noteedge.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.noteedge.core.designsystem.theme.NoteEdgeTheme
import com.noteedge.core.designsystem.theme.ThemeMode
import com.noteedge.app.di.AppInfo
import org.koin.compose.koinInject
import androidx.compose.ui.platform.LocalInspectionMode

@Composable
fun App() {
    var themeMode by remember {
        mutableStateOf(ThemeMode.SYSTEM)
    }

    val appInfo = if (LocalInspectionMode.current) {
        AppInfo()
    } else {
        koinInject<AppInfo>()
    }

    NoteEdgeTheme(themeMode = themeMode) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = NoteEdgeTheme.colors.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .verticalScroll(rememberScrollState())
                    .padding(NoteEdgeTheme.spacing.screenPadding),
                verticalArrangement = Arrangement.spacedBy(
                    NoteEdgeTheme.spacing.large
                )
            ) {

                Text(
                    text = "${appInfo.appName} • Koin initialized",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "NoteEdge",
                    style = NoteEdgeTheme.typography.headlineLarge,
                    color = NoteEdgeTheme.extendedColors.brandPrimary
                )

                Text(
                    text = "Capture your thoughts.",
                    style = NoteEdgeTheme.typography.bodyLarge
                )

                Text(
                    text = "Design System Preview",
                    style = NoteEdgeTheme.typography.titleLarge
                )

                HorizontalDivider(
                    color = NoteEdgeTheme.extendedColors.divider
                )

                Text(
                    text = "Appearance",
                    style = NoteEdgeTheme.typography.titleMedium
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ThemeMode.entries.forEach { mode ->

                        FilterChip(
                            selected = themeMode == mode,
                            onClick = {
                                themeMode = mode
                            },
                            label = {
                                Text(
                                    text = mode.name.lowercase()
                                        .replaceFirstChar {
                                            it.uppercase()
                                        }
                                )
                            }
                        )
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = NoteEdgeTheme.shapes.large
                ) {
                    Column(
                        modifier = Modifier.padding(
                            NoteEdgeTheme.spacing.large
                        ),
                        verticalArrangement =
                            Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = "Typography",
                            style = NoteEdgeTheme.typography.titleLarge
                        )

                        Text(
                            text = "00:12:48",
                            style = NoteEdgeTheme.typography.displayMedium
                        )

                        Text(
                            text = "Weekly team meeting",
                            style = NoteEdgeTheme.typography.titleMedium
                        )

                        Text(
                            text = "Your recordings stay on your device.",
                            style = NoteEdgeTheme.typography.bodyMedium
                        )

                        Text(
                            text = "12 minutes ago",
                            style = NoteEdgeTheme.typography.labelSmall
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .background(
                            brush = NoteEdgeTheme.gradients.primary,
                            shape = NoteEdgeTheme.shapes.large
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Start Recording",
                        color = Color.White,
                        style = NoteEdgeTheme.typography.labelLarge
                    )
                }

                Text(
                    text = "Recording in progress",
                    color = NoteEdgeTheme.extendedColors.recording
                )

                Text(
                    text = "Recording paused",
                    color = NoteEdgeTheme.extendedColors.paused
                )

                Text(
                    text = "Transcription completed",
                    color = NoteEdgeTheme.extendedColors.success
                )

                Text(
                    text = "Downloading AI model",
                    color = NoteEdgeTheme.extendedColors.info
                )
            }
        }
    }
}
