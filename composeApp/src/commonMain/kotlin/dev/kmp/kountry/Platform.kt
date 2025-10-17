package dev.kmp.kountry

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform