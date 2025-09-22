package org.alexcawl.serpent.convention.plugin.module

import org.alexcawl.serpent.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.serpent.convention.plugin.configuration.AndroidConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.DetektConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.JsConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.JvmConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.WasmJsConfigurationPlugin
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

public abstract class ModulePlugin : Plugin<Project> {
    override fun apply(target: Project) {
        // Platforms
        target.plugins.apply(type = AndroidConfigurationPlugin::class)
        target.plugins.apply(type = JsConfigurationPlugin::class)
        target.plugins.apply(type = JvmConfigurationPlugin::class)
        target.plugins.apply(type = WasmJsConfigurationPlugin::class)
        // Detekt
        target.plugins.apply(type = DetektConfigurationPlugin::class)
        // Configure
        target.kotlinMultiplatformConfiguration(KotlinMultiplatformExtension::explicitApi)
        target.execute()
    }

    public abstract fun Project.execute()

    protected companion object Plugins {
        public const val COMPOSE_MULTIPLATFORM_PLUGIN_ID: String = "org.jetbrains.compose"
        public const val COMPOSE_COMPILER_PLUGIN_ID: String = "org.jetbrains.kotlin.plugin.compose"
        public const val KOTLIN_MULTIPLATFORM_PLUGIN_ID: String = "org.jetbrains.kotlin.multiplatform"
        public const val ANDROID_APPLICATION_PLUGIN_ID: String = "com.android.application"
        public const val ANDROID_LIBRARY_PLUGIN_ID: String = "com.android.library"
    }
}
