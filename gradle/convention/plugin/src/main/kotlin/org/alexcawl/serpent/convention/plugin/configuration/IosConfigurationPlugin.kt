package org.alexcawl.serpent.convention.plugin.configuration

import org.alexcawl.serpent.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.serpent.convention.common.system.OperatingSystem
import org.alexcawl.serpent.convention.plugin.ConditionPlugin
import org.gradle.api.Project

internal class IosConfigurationPlugin : ConditionPlugin() {
    override fun Project.condition(): ConditionResult {
        val currentOperatingSystem: OperatingSystem = OperatingSystem.currentOperatingSystem
        return if (currentOperatingSystem == OperatingSystem.MAC_OS) {
            ConditionResult.True
        } else {
            ConditionResult.False(cause = "Your operating system should be macOS, but not the $currentOperatingSystem instead")
        }
    }

    override fun Project.executeAfterCondition() {
        kotlinMultiplatformConfiguration {
            iosX64()
            iosArm64()
            iosSimulatorArm64()
        }
    }
}
