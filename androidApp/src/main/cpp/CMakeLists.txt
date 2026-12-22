cmake_minimum_required(VERSION 3.22.1)

project(
        noteedge_whisper
        LANGUAGES C CXX
)

# C++ configuration
set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)
set(CMAKE_POSITION_INDEPENDENT_CODE ON)

# Generate compiler commands for verification
set(CMAKE_EXPORT_COMPILE_COMMANDS ON)

# Whisper source directory
set(
        WHISPER_DIR
        "${CMAKE_CURRENT_SOURCE_DIR}/../../../../native/whisper.cpp"
)

if(NOT EXISTS "${WHISPER_DIR}/CMakeLists.txt")
    message(FATAL_ERROR "Whisper.cpp source directory not found")
endif()

# Static dependencies
set(BUILD_SHARED_LIBS OFF CACHE BOOL "" FORCE)

# Disable unnecessary targets
set(WHISPER_BUILD_TESTS OFF CACHE BOOL "" FORCE)
set(WHISPER_BUILD_EXAMPLES OFF CACHE BOOL "" FORCE)
set(WHISPER_BUILD_SERVER OFF CACHE BOOL "" FORCE)

# CPU configuration
set(GGML_NATIVE OFF CACHE BOOL "" FORCE)
set(GGML_OPENMP OFF CACHE BOOL "" FORCE)
set(GGML_CPU_ALL_VARIANTS OFF CACHE BOOL "" FORCE)
set(GGML_BACKEND_DL OFF CACHE BOOL "" FORCE)
set(GGML_LLAMAFILE OFF CACHE BOOL "" FORCE)

# Include Whisper engine
add_subdirectory(
        "${WHISPER_DIR}"
        "${CMAKE_CURRENT_BINARY_DIR}/whisper-build"
        EXCLUDE_FROM_ALL
)

# NoteEdge JNI library
add_library(
        noteedge_whisper
        SHARED
        whisper_jni.cpp
)

# ==========================================
# Native AI Performance Optimization
# ==========================================

# Whisper inference engine
target_compile_options(
        whisper
        PRIVATE
        -O3
)

# GGML computation library
target_compile_options(
        ggml
        PRIVATE
        -O3
)

# GGML core operations
target_compile_options(
        ggml-base
        PRIVATE
        -O3
)

# GGML CPU backend
target_compile_options(
        ggml-cpu
        PRIVATE
        -O3
)

# NoteEdge JNI bridge
target_compile_options(
        noteedge_whisper
        PRIVATE
        -O3
)

# Link dependencies
target_link_libraries(
        noteedge_whisper
        PRIVATE
        whisper
        android
        log
)