package org.alexcawl.serpent.shared.kmp

public interface Platform {
    public val name: String
}

public expect fun getPlatform(): Platform
