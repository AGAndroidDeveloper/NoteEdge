package com.noteedge.app.di



import org.koin.core.KoinApplication
import org.koin.core.context.startKoin

internal fun initializeKoin(
    configuration: KoinApplication.() -> Unit = {}
) {
    startKoin {

        configuration()

        modules(
            appModule,
            platformModule()
        )
    }
}