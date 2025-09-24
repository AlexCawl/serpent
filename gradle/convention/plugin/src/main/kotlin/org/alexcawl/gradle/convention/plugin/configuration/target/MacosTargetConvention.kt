package org.alexcawl.gradle.convention.plugin.configuration.target

import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project

internal class MacosTargetConvention(
    override val moduleType: ModuleType,
) : TargetConvention {

    override fun Project.install() {
        kotlinMultiplatformConfiguration {
            macosX64()
            macosArm64()
        }
    }
}
