package org.alexcawl.gradle.convention.plugin.configuration.compose

import org.alexcawl.gradle.convention.common.convention.Convention
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project
import org.gradle.kotlin.dsl.findByType
import org.jetbrains.compose.ComposePlugin
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

internal interface ComposeConvention : Convention {
    val moduleType: ModuleType

    override fun Project.install() {
        installConfiguration()
        when (val composeDependencies: ComposePlugin.Dependencies? = compose) {
            null -> error("Compose plugin is not applied. Skipping installation of Compose dependencies in ${project.name}")
            else -> installDependencies(composeDependencies = composeDependencies)
        }
    }

    fun Project.installConfiguration(): Unit = Unit

    fun Project.installDependencies(composeDependencies: ComposePlugin.Dependencies): Unit = Unit

    private val Project.compose: ComposePlugin.Dependencies?
        get() = extensions.findByType<KotlinMultiplatformExtension>()
            ?.extensions
            ?.getByName("compose") as? ComposePlugin.Dependencies
}
