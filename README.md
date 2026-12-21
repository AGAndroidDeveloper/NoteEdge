![NoteEdge — Offline voice notes for Android and iOS, in development](docs/readme/cover.svg)

<p align="center">
  <strong>Kotlin Multiplatform</strong> &nbsp; · &nbsp; <strong>Compose Multiplatform</strong> &nbsp; · &nbsp; <strong>On-device speech recognition</strong>
</p>

<p align="center">
  <a href="#design-preview">Design preview</a> &nbsp;·&nbsp;
  <a href="#run-locally">Run locally</a> &nbsp;·&nbsp;
  <a href="#architecture">Architecture</a> &nbsp;·&nbsp;
  <a href="#roadmap">Roadmap</a>
</p>

# NoteEdge

Remember a decision from a meeting but can't find it in a 45-minute recording? NoteEdge is being built so you can search for a phrase, tap its timestamp, and hear the original conversation. The goal is to keep the recording and transcription on your device, even in airplane mode.

> [!NOTE]
> **Current build** · The shared theme demo runs on Android and iPhone. The project is at the system bar and dependency injection stage. Recording, transcription, and search are planned features.

## Design preview

These are design mockups. The gallery follows your light or dark appearance.

<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/readme/Home-Dark.webp">
    <img src="docs/readme/Home-Light.webp" alt="Home with recording and import actions" width="23%">
  </picture>
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/readme/Recording-Dark.webp">
    <img src="docs/readme/Recording-Light.webp" alt="Recording timer and waveform" width="23%">
  </picture>
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/readme/Editor-Dark.webp">
    <img src="docs/readme/Editor-Light.webp" alt="Transcript with timestamps and audio playback" width="23%">
  </picture>
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/readme/Library-Dark.webp">
    <img src="docs/readme/Library-Light.webp" alt="Library with search and folders" width="23%">
  </picture>
</p>

| Home | Recording | Editor | Library |
| --- | --- | --- | --- |
| Start a note or import audio. | Pause and resume a recording. | Review a transcript alongside the audio. | Find notes by text or folder. |

## Run locally

Use **JDK 21**, Android Studio, and the included Gradle wrapper. The Android build targets API 37, compiles against SDK 37.1, and supports devices running API 24 or later. The current demo needs no API key or speech model.

```bash
git clone https://github.com/AGAndroidDeveloper/NoteEdge.git
cd NoteEdge
```

### Android

Open the project root in Android Studio, let Gradle sync, and run the `androidApp` configuration on a device or emulator. To build the debug APK from the terminal, run

```bash
./gradlew :androidApp:assembleDebug
```

### iOS

On a Mac with Xcode, open the iOS project from the repository root.

```bash
open iosApp/iosApp.xcodeproj
```

Select the `iosApp` scheme and an Apple silicon simulator or a connected iPhone. For a physical device, choose your signing team in **Signing & Capabilities**. Press **⌘R** to run.

### Check the shared UI

Switch between **Light**, **Dark**, and **System** on the theme demo. With System selected, change the device appearance and confirm the screen follows it. On Android, check that the status bar icons remain readable in both modes.

## Architecture

The Android activity and the iOS view controller host the same Compose entry point, `App()`. Shared UI code consumes a dedicated design system. Platform-specific code lives in the corresponding Kotlin source set.

| Location | Responsibility |
| --- | --- |
| `androidApp/` | Android application, activity, manifest, and launcher resources |
| `iosApp/` | SwiftUI entry point, Xcode project, and iOS configuration |
| `shared/src/commonMain/` | Shared Compose entry point and application logic |
| `shared/src/androidMain/` and `shared/src/iosMain/` | Platform integrations and the iOS Compose host |
| `core/designsystem/` | Material 3 color schemes, Inter typography, shapes, spacing, and gradients |

### Planned transcription flow

```mermaid
flowchart TD
    A[Record audio] --> C[Prepare audio samples]
    B[Import a file] --> C
    C --> D[Run whisper.cpp on device]
    D --> E[Timestamped transcript]
    E --> F[Edit and save locally]
    E --> G[Jump to matching audio]
```

The first [whisper.cpp](https://github.com/ggml-org/whisper.cpp) experiment will use a short, prerecorded clip on a physical device. With the model already stored locally, the test will run in airplane mode. Measuring transcription time, peak memory, and transcript quality will help determine which model to offer first.

## Roadmap

- [x] Launch the shared Compose UI on Android and iPhone.
- [x] Build the light and dark themes with shared typography and spacing.
- [ ] Verify Android system bars and Koin startup on both platforms.
- [ ] Save theme preferences with DataStore across restarts.
- [ ] Add type-safe navigation, MVI state handling, and Room Multiplatform storage.
- [ ] Validate offline transcription on a real device with a sample clip.
- [ ] Connect the recorder and add local model management.
- [ ] Build the recording, editing, and library screens around the tested workflow.

---

<p align="center">
  Built by <a href="https://github.com/AGAndroidDeveloper"><strong>Ankit Gupta</strong></a>
</p>
