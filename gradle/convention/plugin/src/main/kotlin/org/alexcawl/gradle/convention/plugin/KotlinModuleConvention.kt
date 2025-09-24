package org.alexcawl.gradle.convention.plugin

import org.alexcawl.gradle.convention.common.convention.Convention
import org.alexcawl.gradle.convention.common.convention.applyConvention
import org.alexcawl.gradle.convention.plugin.configuration.DetektConvention.Companion.detektConvention
import org.alexcawl.gradle.convention.plugin.configuration.KotlinCoroutinesConvention
import org.alexcawl.gradle.convention.plugin.configuration.KotlinMultiplatformConvention
import org.alexcawl.gradle.convention.plugin.configuration.KotlinSerializationConvention
import org.gradle.api.Project

internal class KotlinModuleConvention(
    private val moduleType: ModuleType,
    private val kmpTargets: List<KmpTarget>,
) : Convention {

    override fun Project.install() {
        plugins.apply(KOTLIN_MULTIPLATFORM_PLUGIN_ID)
        when (moduleType) {
            ModuleType.APPLICATION -> plugins.apply(ANDROID_APPLICATION_PLUGIN_ID)
            ModuleType.LIBRARY -> plugins.apply(ANDROID_LIBRARY_PLUGIN_ID)
        }
        applyConvention(
            convention = KotlinMultiplatformConvention(
                moduleType = moduleType,
                kmpTargets = kmpTargets,
            ),
        )
        applyConvention(convention = KotlinCoroutinesConvention())
        plugins.apply(KOTLIN_SERIALIZATION_PLUGIN_ID)
        applyConvention(convention = KotlinSerializationConvention())
        plugins.apply(DETEKT_PLUGIN_ID)
        applyConvention(convention = detektConvention())
    }

    private companion object Plugins {
        private const val KOTLIN_MULTIPLATFORM_PLUGIN_ID: String = "org.jetbrains.kotlin.multiplatform"
        private const val ANDROID_APPLICATION_PLUGIN_ID: String = "com.android.application"
        private const val ANDROID_LIBRARY_PLUGIN_ID: String = "com.android.library"
        private const val DETEKT_PLUGIN_ID = "io.gitlab.arturbosch.detekt"
        private const val KOTLIN_SERIALIZATION_PLUGIN_ID = "org.jetbrains.kotlin.plugin.serialization"
    }
}
