package com.noteedge.app.preferences

import com.noteedge.core.designsystem.theme.ThemeMode
import kotlin.test.Test
import kotlin.test.assertEquals

class ThemeCodecTest {
    @Test fun defaultsToSystem() {
        assertEquals(ThemeMode.SYSTEM, decodeTheme(null))
        assertEquals(ThemeMode.SYSTEM, decodeTheme("unknown"))
    }

    @Test fun everyModeRoundTrips() {
        ThemeMode.entries.forEach { assertEquals(it, decodeTheme(encodeTheme(it))) }
    }
}
