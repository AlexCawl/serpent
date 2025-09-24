package org.alexcawl.gradle.convention.plugin.configuration

import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.common.plugin.ExtensionPlugin
import org.alexcawl.gradle.convention.plugin.entity.ModuleType
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget
import kotlin.reflect.KClass

internal data class IosTargetConfigurationExtension(val moduleType: ModuleType)

internal class IosTargetConfigurationPlugin : ExtensionPlugin<IosTargetConfigurationExtension>() {
    override val extensionType: KClass<IosTargetConfigurationExtension> by extension()

    override fun Project.execute(extension: IosTargetConfigurationExtension) {
        kotlinMultiplatformConfiguration {
            listOf<KotlinNativeTarget>(
                iosArm64(),
                iosSimulatorArm64()
            ).forEach { kotlinNativeTarget: KotlinNativeTarget ->
                when (extension.moduleType) {
                    ModuleType.LIBRARY -> Unit
                    ModuleType.APPLICATION -> {
                        kotlinNativeTarget.binaries.framework {
                            baseName = project.name
                            isStatic = true
                        }
                    }
                }
            }
        }
    }
}
