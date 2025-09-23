package org.alexcawl.serpent.shared.kmp

public actual fun getTarget(): Target = WebTarget()

private class WebTarget : Target {
    override val name: String = "Web"
}
