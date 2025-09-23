package org.alexcawl.serpent.shared.kmp

public actual fun getTarget(): Target = AndroidTarget()

private class AndroidTarget : Target {
    override val name: String = "Android"
}
