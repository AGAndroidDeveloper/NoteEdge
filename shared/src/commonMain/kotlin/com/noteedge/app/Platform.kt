package com.noteedge.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
