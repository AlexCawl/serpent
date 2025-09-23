package org.alexcawl.gradle.convention.plugin.util

import org.alexcawl.gradle.convention.common.localProperties
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget.ANDROID
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget.IOS
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget.JS
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget.JVM
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget.LINUX
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget.MACOS
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget.WASM_JS
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget.WINDOWS
import org.gradle.api.Project

internal fun Project.resolveEnabledKmpTargets(): List<KmpTarget> {
    val allKmpTargets: List<KmpTarget> = listOf(
        ANDROID,
        IOS,
        JS,
        WASM_JS,
        JVM,
        LINUX,
        WINDOWS,
        MACOS,
    )
    val property = localProperties["enabledKmpTargets"] ?: findProperty("enabledKmpTargets")
    return when (property) {
        null -> allKmpTargets
        else -> property.toString().split(",")
            .mapNotNull { code: String ->
                allKmpTargets.find { kmpTarget: KmpTarget ->
                    kmpTarget.code == code
                }
            }.ifEmpty { allKmpTargets }
    }
}
