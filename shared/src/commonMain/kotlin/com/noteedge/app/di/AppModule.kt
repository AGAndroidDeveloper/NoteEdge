package com.noteedge.app.di

import org.koin.dsl.module

internal val appModule = module {

    // Shared application dependencies

    single { AppInfo() }
}

internal class AppInfo {

    val appName: String = "NoteEdge"
}