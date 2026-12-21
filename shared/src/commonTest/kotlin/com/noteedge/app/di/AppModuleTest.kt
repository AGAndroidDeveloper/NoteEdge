package com.noteedge.app.di

import org.koin.dsl.koinApplication
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

class AppModuleTest {

    @Test
    fun shouldResolveAppInfoAsSingleton() {

        val application = koinApplication {
            modules(appModule)
        }

        try {
            val first = application.koin.get<AppInfo>()
            val second = application.koin.get<AppInfo>()

            assertEquals(
                "NoteEdge",
                first.appName
            )

            assertSame(first, second)

        } finally {
            application.close()
        }
    }
}