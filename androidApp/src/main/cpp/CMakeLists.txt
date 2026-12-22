cmake_minimum_required(VERSION 3.22.1)

project(
        noteedge_whisper
        LANGUAGES C CXX
)

# C++ configuration
set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)
set(CMAKE_POSITION_INDEPENDENT_CODE ON)

# Whisper.cpp source directory
set(
        WHISPER_DIR
        "${CMAKE_CURRENT_SOURCE_DIR}/../../../../native/whisper.cpp"
)

# Validate Whisper.cpp source
if(NOT EXISTS "${WHISPER_DIR}/CMakeLists.txt")
    message(FATAL_ERROR "Whisper.cpp source directory not found")
endif()

# Build Whisper and GGML as static libraries
set(BUILD_SHARED_LIBS OFF CACHE BOOL "" FORCE)

# Disable unnecessary Whisper targets
set(WHISPER_BUILD_TESTS OFF CACHE BOOL "" FORCE)
set(WHISPER_BUILD_EXAMPLES OFF CACHE BOOL "" FORCE)
set(WHISPER_BUILD_SERVER OFF CACHE BOOL "" FORCE)

# Android CPU configuration
set(GGML_NATIVE OFF CACHE BOOL "" FORCE)
set(GGML_OPENMP OFF CACHE BOOL "" FORCE)
set(GGML_CPU_ALL_VARIANTS OFF CACHE BOOL "" FORCE)
set(GGML_BACKEND_DL OFF CACHE BOOL "" FORCE)
set(GGML_LLAMAFILE OFF CACHE BOOL "" FORCE)

# Include Whisper.cpp
add_subdirectory(
        "${WHISPER_DIR}"
        "${CMAKE_CURRENT_BINARY_DIR}/whisper-build"
        EXCLUDE_FROM_ALL
)

# Create NoteEdge JNI library
add_library(
        noteedge_whisper
        SHARED
        whisper_jni.cpp
)

# Link native dependencies
target_link_libraries(
        noteedge_whisper
        PRIVATE
        whisper
        android
        log
)