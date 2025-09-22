package org.alexcawl.serpent.convention.plugin.configuration

import org.alexcawl.serpent.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.serpent.convention.common.system.OperatingSystem
import org.alexcawl.serpent.convention.plugin.ConditionPlugin
import org.gradle.api.Project

internal class MingwConfigurationPlugin : ConditionPlugin() {
    override fun Project.condition(): ConditionResult {
        val currentOperatingSystem: OperatingSystem = OperatingSystem.currentOperatingSystem
        return if (currentOperatingSystem == OperatingSystem.WINDOWS) {
            ConditionResult.True
        } else {
            ConditionResult.False(cause = "Your operating system should be windows, but not the $currentOperatingSystem instead")
        }
    }

    override fun Project.executeAfterCondition() {
        kotlinMultiplatformConfiguration {
            mingwX64()
        }
    }
}
