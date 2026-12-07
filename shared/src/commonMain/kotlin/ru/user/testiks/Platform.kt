package ru.user.testiks

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
