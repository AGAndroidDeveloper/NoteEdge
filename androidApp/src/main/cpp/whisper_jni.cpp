#include <jni.h>
#include <android/log.h>
#include "whisper.h"

#define LOG_TAG "NoteEdgeWhisper"

#define LOGI(...) \
    __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)

#define LOGE(...) \
    __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)

extern "C"
JNIEXPORT jstring JNICALL
Java_com_noteedge_app_whisper_WhisperNative_getSystemInfo(
        JNIEnv *env,
        jobject /* instance */
) {

    LOGI("Whisper JNI bridge initialized");

    const char *systemInfo = whisper_print_system_info();

    if (systemInfo == nullptr) {
        LOGE("Unable to retrieve Whisper system information");

        return env->NewStringUTF(
                "Whisper system information unavailable"
        );
    }

    LOGI("Whisper system information: %s", systemInfo);

    return env->NewStringUTF(systemInfo);
}