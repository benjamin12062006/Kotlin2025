package com.proyecto

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform