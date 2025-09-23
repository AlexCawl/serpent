@file:OptIn(ExperimentalStdlibApi::class)

package org.alexcawl.gradle.convention.plugin.entity

internal enum class KmpTarget(public val code: String) {
    ANDROID(code = "android"),
    IOS(code = "ios"),
    JS(code = "js"),
    WASM_JS(code = "wasmJs"),
    JVM(code = "jvm"),
    LINUX(code = "linux"),
    WINDOWS(code = "windows"),
    MACOS(code = "macos");
}
