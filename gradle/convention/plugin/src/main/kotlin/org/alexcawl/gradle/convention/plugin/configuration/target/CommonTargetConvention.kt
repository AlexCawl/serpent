package org.alexcawl.gradle.convention.plugin.configuration.target

import org.alexcawl.gradle.convention.common.commonTestDependencies
import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.common.libs
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project

internal class CommonTargetConvention(
    override val moduleType: ModuleType,
) : TargetConvention {

    override fun Project.install() {
        kotlinMultiplatformConfiguration {
            explicitApi()
        }
        commonTestDependencies {
            implementation(libs.libraries.common.kotlinTest)
        }
    }
}
