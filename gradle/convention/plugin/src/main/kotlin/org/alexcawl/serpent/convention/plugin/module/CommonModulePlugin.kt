package org.alexcawl.serpent.convention.plugin.module

import org.alexcawl.serpent.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.serpent.convention.plugin.ExtensionPlugin
import org.alexcawl.serpent.convention.plugin.configuration.AndroidConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.IosConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.JsConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.JvmConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.LinuxConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.MacosConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.MingwConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.configuration.WasmJsConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.applyPlugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import kotlin.reflect.KClass

internal data class CommonModuleExtension(
    val moduleType: ModuleType,
    val composeMode: ComposeMode,
    val kmpTargets: List<KmpTarget>,
)

internal class CommonModulePlugin : ExtensionPlugin<CommonModuleExtension>() {
    override val extensionType: KClass<CommonModuleExtension>
        get() = CommonModuleExtension::class

    override fun Project.execute(extension: CommonModuleExtension) {
        // Common
        plugins.apply(KOTLIN_MULTIPLATFORM_PLUGIN_ID)
        kotlinMultiplatformConfiguration(KotlinMultiplatformExtension::explicitApi)
        when (extension.moduleType) {
            ModuleType.LIBRARY -> plugins.apply(ANDROID_LIBRARY_PLUGIN_ID)
            ModuleType.APPLICATION -> plugins.apply(ANDROID_APPLICATION_PLUGIN_ID)
        }
        when (extension.composeMode) {
            ComposeMode.DISABLED -> Unit
            ComposeMode.ENABLED -> {
                plugins.apply(COMPOSE_MULTIPLATFORM_PLUGIN_ID)
                plugins.apply(COMPOSE_COMPILER_PLUGIN_ID)
                applyPlugin<ComposeModuleExtension, ComposeModulePlugin> {
                    ComposeModuleExtension(moduleType = extension.moduleType)
                }
            }
        }

        // Platforms
        extension.kmpTargets.forEach { kmpTarget: KmpTarget ->
            when (kmpTarget) {
                KmpTarget.ANDROID -> plugins.apply(type = AndroidConfigurationPlugin::class)
                KmpTarget.IOS -> plugins.apply(type = IosConfigurationPlugin::class)
                KmpTarget.JS -> plugins.apply(type = JsConfigurationPlugin::class)
                KmpTarget.WASM_JS -> plugins.apply(type = WasmJsConfigurationPlugin::class)
                KmpTarget.JVM -> plugins.apply(type = JvmConfigurationPlugin::class)
                KmpTarget.LINUX -> plugins.apply(type = LinuxConfigurationPlugin::class)
                KmpTarget.WINDOWS -> plugins.apply(type = MingwConfigurationPlugin::class)
                KmpTarget.MACOS -> plugins.apply(type = MacosConfigurationPlugin::class)
            }
        }

        // Detekt
        plugins.apply(DETEKT_PLUGIN_ID)
        applyPlugin<DetektModuleExtension, DetektModulePlugin> {
            DetektModuleExtension(
                configFilePath = "${rootDir}/detekt.yml",
                kmpTargets = extension.kmpTargets
            )
        }
    }

    private companion object Plugins {
        private const val COMPOSE_MULTIPLATFORM_PLUGIN_ID: String = "org.jetbrains.compose"
        private const val COMPOSE_COMPILER_PLUGIN_ID: String = "org.jetbrains.kotlin.plugin.compose"
        private const val KOTLIN_MULTIPLATFORM_PLUGIN_ID: String = "org.jetbrains.kotlin.multiplatform"
        private const val ANDROID_APPLICATION_PLUGIN_ID: String = "com.android.application"
        private const val ANDROID_LIBRARY_PLUGIN_ID: String = "com.android.library"
        private const val DETEKT_PLUGIN_ID = "io.gitlab.arturbosch.detekt"
    }
}
