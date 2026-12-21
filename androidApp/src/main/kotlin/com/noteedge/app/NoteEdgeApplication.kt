package com.noteedge.app

import android.app.Application
import com.noteedge.app.di.initAndroidKoin

class NoteEdgeApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        initAndroidKoin(this)
    }
}