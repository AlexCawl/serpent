package org.alexcawl.serpent.shared.kmp

public class Greeting {
    private val platform = getPlatform()
    private val target = getTarget()

    public fun greet(): String {
        return "Hello, ${platform.name}! Compiled for ${target.name}."
    }
}
