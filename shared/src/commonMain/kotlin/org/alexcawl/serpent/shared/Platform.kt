package org.alexcawl.serpent.shared

public interface Platform {
    public val name: String
}

public expect fun getPlatform(): Platform
