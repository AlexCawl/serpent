package org.alexcawl.serpent

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform