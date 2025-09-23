package org.alexcawl.gradle.convention.plugin.configuration

import org.alexcawl.gradle.convention.common.configuration.javaCompilerConfiguration
import org.alexcawl.gradle.convention.common.configuration.kotlinCompilerConfiguration
import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.common.javaCompileTargetVersionValue
import org.alexcawl.gradle.convention.common.libs
import org.alexcawl.gradle.convention.common.plugin.DslPlugin
import org.alexcawl.gradle.convention.common.toJvmTarget
import org.alexcawl.gradle.convention.common.toKotlinVersion
import org.gradle.api.Project

internal class JvmTargetConfigurationPlugin : DslPlugin() {
    override fun Project.execute() {
        kotlinCompilerConfiguration {
            jvmTarget.set(javaCompileTargetVersionValue.toJvmTarget())
            languageVersion.set(libs.versions.version.common.kotlinLanguage.get().toKotlinVersion())
        }
        javaCompilerConfiguration {
            sourceCompatibility = javaCompileTargetVersionValue
            targetCompatibility = javaCompileTargetVersionValue
        }
        kotlinMultiplatformConfiguration {
            jvm()
        }
    }
}
