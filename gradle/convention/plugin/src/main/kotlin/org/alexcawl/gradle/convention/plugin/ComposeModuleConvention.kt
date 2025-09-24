package org.alexcawl.gradle.convention.plugin

import org.alexcawl.gradle.convention.common.convention.Convention
import org.alexcawl.gradle.convention.common.convention.applyConvention
import org.alexcawl.gradle.convention.plugin.configuration.ComposeMultiplatformConvention
import org.gradle.api.Project

internal class ComposeModuleConvention(
    private val moduleType: ModuleType,
    private val kmpTargets: List<KmpTarget>,
) : Convention {

    override fun Project.install() {
        applyConvention(
            convention = KotlinModuleConvention(
                moduleType = moduleType,
                kmpTargets = kmpTargets,
            ),
        )
        plugins.apply(COMPOSE_MULTIPLATFORM_PLUGIN_ID)
        plugins.apply(COMPOSE_COMPILER_PLUGIN_ID)
        applyConvention(
            convention = ComposeMultiplatformConvention(
                moduleType = moduleType,
                kmpTargets = kmpTargets,
            ),
        )
    }

    private companion object Plugins {
        private const val COMPOSE_MULTIPLATFORM_PLUGIN_ID: String = "org.jetbrains.compose"
        private const val COMPOSE_COMPILER_PLUGIN_ID: String = "org.jetbrains.kotlin.plugin.compose"
    }
}
