package org.alexcawl.gradle.convention.plugin.util

import org.alexcawl.gradle.convention.common.libs
import org.gradle.api.Project
import org.gradle.nativeplatform.platform.OperatingSystem
import org.gradle.nativeplatform.platform.internal.ArchitectureInternal
import org.gradle.nativeplatform.platform.internal.DefaultNativePlatform

// Workaround for problem with skiko native distribution
// https://github.com/JetBrains/compose-multiplatform/issues/3123
internal val Project.skikoNativeDistribution: String
    get() {
        val targetOs: OperatingSystem = DefaultNativePlatform.getCurrentOperatingSystem()
        val targetOsName: String = when {
            targetOs.isLinux -> "linux"
            targetOs.isMacOsX -> "macos"
            targetOs.isWindows -> "windows"
            else -> error("Unsupported operating system: ${targetOs.displayName}")
        }
        val targetArch: ArchitectureInternal = DefaultNativePlatform.getCurrentArchitecture()
        val targetArchName: String = when {
            targetArch.isAmd64 -> "x64"
            targetArch.isArm64 -> "arm64"
            else -> error("Unsupported architecture: ${targetArch.displayName}")
        }
        val version: String = libs.versions.version.common.skiko.get()
        val target = "${targetOsName}-${targetArchName}"
        return "org.jetbrains.skiko:skiko-awt-runtime-$target:$version"
    }
