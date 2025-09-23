package org.alexcawl.serpent.shared.kmp

public actual fun getPlatform(): Platform = JvmPlatform()

private class JvmPlatform : Platform {
    override val name: String = "JVM"
}
