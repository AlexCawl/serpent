package org.alexcawl.serpent.shared.kmp

public actual fun getTarget(): Target = JvmTarget()

private class JvmTarget : Target {
    override val name: String = "JVM"
}
