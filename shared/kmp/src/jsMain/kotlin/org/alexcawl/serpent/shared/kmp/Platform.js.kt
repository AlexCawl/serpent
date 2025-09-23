package org.alexcawl.serpent.shared.kmp

public actual fun getPlatform(): Platform = JsPlatform()

private class JsPlatform : Platform {
    override val name: String = "Web with Kotlin/JS"
}
