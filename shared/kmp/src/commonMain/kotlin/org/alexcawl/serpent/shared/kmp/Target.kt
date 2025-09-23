package org.alexcawl.serpent.shared.kmp

public interface Target {
    public val name: String
}

public expect fun getTarget(): Target
