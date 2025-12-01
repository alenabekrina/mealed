package com.alenabekrina.mealed

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform