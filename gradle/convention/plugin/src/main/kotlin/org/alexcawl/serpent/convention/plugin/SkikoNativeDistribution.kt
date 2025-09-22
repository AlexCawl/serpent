package org.alexcawl.serpent.convention.plugin

import org.alexcawl.serpent.convention.common.libs
import org.alexcawl.serpent.convention.common.system.Architecture
import org.alexcawl.serpent.convention.common.system.OperatingSystem
import org.gradle.api.Project

// Workaround for problem with skiko native distribution
// https://github.com/JetBrains/compose-multiplatform/issues/3123
internal val Project.skikoNativeDistribution: String
    get() {
        val targetOs: OperatingSystem = OperatingSystem.currentOperatingSystem
        val targetArch: Architecture = Architecture.currentArchitecture
        val version: String = libs.versions.version.common.skiko.get()
        val target = "${targetOs.code}-${targetArch.code}"
        return "org.jetbrains.skiko:skiko-awt-runtime-$target:$version"
    }
