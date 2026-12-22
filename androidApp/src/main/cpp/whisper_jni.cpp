#include <jni.h>
#include <android/log.h>
#include "whisper.h"
#include <memory>
#include <vector>
#include <string>
#include <chrono>
#include <algorithm>
#include <memory>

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

extern "C"
JNIEXPORT jboolean JNICALL
Java_com_noteedge_app_whisper_WhisperNative_testModelLoading(
        JNIEnv *env,
        jobject /* instance */,
        jstring modelPath
) {

    if (modelPath == nullptr) {
        LOGE("Model path is null");
        return JNI_FALSE;
    }

    const char *path = env->GetStringUTFChars(
            modelPath,
            nullptr
    );

    if (path == nullptr) {
        LOGE("Failed to read model path");
        return JNI_FALSE;
    }

    LOGI("Starting Whisper model loading");

    try {

        auto params = whisper_context_default_params();

        // CPU inference for initial testing
        params.use_gpu = false;

        std::unique_ptr<
                whisper_context,
                decltype(&whisper_free)
        > context(
                whisper_init_from_file_with_params(
                        path,
                        params
                ),
                whisper_free
        );

        env->ReleaseStringUTFChars(modelPath, path);
        path = nullptr;

        if (!context) {
            LOGE("Failed to initialize Whisper model");
            return JNI_FALSE;
        }

        LOGI("Whisper model loaded successfully");

        LOGI(
                "Multilingual model: %s",
                whisper_is_multilingual(context.get())
                        ? "YES"
                        : "NO"
        );

        context.reset();

        LOGI("Whisper model memory released");

        return JNI_TRUE;

    } catch (...) {

        if (path != nullptr) {
            env->ReleaseStringUTFChars(modelPath, path);
        }

        LOGE("Unexpected native model loading error");

        return JNI_FALSE;
    }
}

extern "C"
JNIEXPORT jbyteArray JNICALL
Java_com_noteedge_app_whisper_WhisperNative_transcribe(
        JNIEnv *env,
        jobject /* instance */,
        jstring modelPath,
        jfloatArray audioData
) {

    if (modelPath == nullptr || audioData == nullptr) {
        LOGE("Invalid model path or audio");
        return nullptr;
    }

    const char *path = env->GetStringUTFChars(
            modelPath,
            nullptr
    );

    if (path == nullptr) {
        return nullptr;
    }

    try {

        const jsize sampleCount =
                env->GetArrayLength(audioData);

        if (sampleCount <= 0 || sampleCount > 16000 * 30) {

            LOGE("Invalid audio length");

            env->ReleaseStringUTFChars(modelPath, path);

            return nullptr;
        }

        LOGI("Audio samples: %d", sampleCount);

        std::vector<float> samples(sampleCount);

        env->GetFloatArrayRegion(
                audioData,
                0,
                sampleCount,
                samples.data()
        );

        if (env->ExceptionCheck()) {
            env->ReleaseStringUTFChars(modelPath, path);
            return nullptr;
        }

        auto modelParams =
                whisper_context_default_params();

        modelParams.use_gpu = false;

        LOGI("Loading Whisper model");

        auto loadStart =
                std::chrono::steady_clock::now();

        std::unique_ptr<
                whisper_context,
                decltype(&whisper_free)
        > context(
                whisper_init_from_file_with_params(
                        path,
                        modelParams
                ),
                whisper_free
        );

        env->ReleaseStringUTFChars(modelPath, path);
        path = nullptr;

        if (!context) {
            LOGE("Model initialization failed");
            return nullptr;
        }

        auto loadEnd =
                std::chrono::steady_clock::now();

        auto loadTime =
                std::chrono::duration_cast<
                        std::chrono::milliseconds
                >(loadEnd - loadStart).count();

        LOGI(
                "Model loading time: %lld ms",
                static_cast<long long>(loadTime)
        );

        auto params = whisper_full_default_params(
                WHISPER_SAMPLING_GREEDY
        );

        params.language = "en";
        params.n_threads = 4;

        params.translate = false;
        params.no_context = true;
        params.no_timestamps = false;

        params.print_progress = false;
        params.print_realtime = false;
        params.print_timestamps = false;
        params.print_special = false;

        LOGI("Starting AI transcription");

        auto inferenceStart =
                std::chrono::steady_clock::now();

        const int result = whisper_full(
                context.get(),
                params,
                samples.data(),
                sampleCount
        );

        auto inferenceEnd =
                std::chrono::steady_clock::now();

        if (result != 0) {
            LOGE("Transcription failed: %d", result);
            return nullptr;
        }

        auto inferenceTime =
                std::chrono::duration_cast<
                        std::chrono::milliseconds
                >(inferenceEnd - inferenceStart).count();

        LOGI(
                "AI inference time: %lld ms",
                static_cast<long long>(inferenceTime)
        );

        const int segmentCount =
                whisper_full_n_segments(context.get());

        LOGI("Total segments: %d", segmentCount);

        std::string transcript;

        for (int i = 0; i < segmentCount; i++) {

            const char *text =
                    whisper_full_get_segment_text(
                            context.get(),
                            i
                    );

            if (text != nullptr) {
                transcript += text;
            }
        }

        context.reset();

        LOGI("Whisper context released");

        jbyteArray output = env->NewByteArray(
                static_cast<jsize>(transcript.size())
        );

        if (output == nullptr) {
            return nullptr;
        }

        if (!transcript.empty()) {
            env->SetByteArrayRegion(
                    output,
                    0,
                    static_cast<jsize>(transcript.size()),
                    reinterpret_cast<const jbyte *>(
                            transcript.data()
                    )
            );
        }

        LOGI("Transcription completed successfully");

        return output;

    } catch (...) {

        if (path != nullptr) {
            env->ReleaseStringUTFChars(modelPath, path);
        }

        LOGE("Unexpected transcription error");

        return nullptr;
    }
}