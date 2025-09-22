@file:OptIn(ExperimentalStdlibApi::class)

package org.alexcawl.serpent.convention.plugin.module

import org.alexcawl.serpent.convention.common.localProperties
import org.gradle.api.Project

public enum class KmpTarget(public val code: String) {
    ANDROID(code = "android"),
    IOS(code = "iOS"),
    JS(code = "js"),
    WASM_JS(code = "wasm"),
    JVM(code = "jvm"),
    LINUX(code = "linux"),
    WINDOWS(code = "windows"),
    MACOS(code = "macOS");

    public companion object {
        public val all: List<KmpTarget> = listOf(
            ANDROID,
            IOS,
            JS,
            WASM_JS,
            JVM,
            LINUX,
            WINDOWS,
            MACOS,
        )
    }
}

internal val Project.enabledKmpTargets: List<KmpTarget>
    get() {
        val allKmpTargets: List<KmpTarget> = KmpTarget.all
        return localProperties["enabledKmpTargets"]
            .toString()
            .split(",")
            .mapNotNull { code: String ->
                allKmpTargets.find { kmpTarget: KmpTarget ->
                    kmpTarget.code == code
                }
            }.ifEmpty { allKmpTargets }
    }
