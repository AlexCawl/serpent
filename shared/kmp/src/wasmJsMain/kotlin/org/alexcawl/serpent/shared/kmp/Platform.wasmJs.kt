package org.alexcawl.serpent.shared.kmp

public actual fun getPlatform(): Platform = WasmJsPlatform()

private class WasmJsPlatform : Platform {
    override val name: String = "Web with Kotlin/Wasm"
}
