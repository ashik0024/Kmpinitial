package org.example.projecttest

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform