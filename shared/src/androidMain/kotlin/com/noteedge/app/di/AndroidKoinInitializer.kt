package com.noteedge.app.di

import android.app.Application
import org.koin.android.ext.koin.androidContext

fun initAndroidKoin(
    application: Application
) {
    initializeKoin {
        androidContext(application)
    }
}