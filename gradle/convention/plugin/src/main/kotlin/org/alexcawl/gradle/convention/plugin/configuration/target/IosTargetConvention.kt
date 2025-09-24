package org.alexcawl.gradle.convention.plugin.configuration.target

import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget

internal class IosTargetConvention private constructor(
    override val moduleType: ModuleType,
    private val baseNameConvention: String,
) : TargetConvention {

    override fun Project.install() {
        kotlinMultiplatformConfiguration {
            listOf<KotlinNativeTarget>(
                iosArm64(),
                iosSimulatorArm64()
            ).forEach { kotlinNativeTarget: KotlinNativeTarget ->
                when (moduleType) {
                    ModuleType.LIBRARY -> Unit
                    ModuleType.APPLICATION -> {
                        kotlinNativeTarget.binaries.framework {
                            baseName = baseNameConvention
                            isStatic = true
                        }
                    }
                }
            }
        }
    }

    internal companion object {
        internal fun Project.iosTargetConvention(
            moduleType: ModuleType,
            baseNameConvention: String = project.name.replaceFirstChar(Char::uppercaseChar),
        ): IosTargetConvention = IosTargetConvention(
            moduleType = moduleType,
            baseNameConvention = baseNameConvention,
        )
    }
}
