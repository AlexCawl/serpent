package org.alexcawl.gradle.convention.plugin.configuration.target

import org.alexcawl.gradle.convention.common.configuration.javaCompilerConfiguration
import org.alexcawl.gradle.convention.common.configuration.kotlinCompilerConfiguration
import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.common.javaCompileTargetVersionValue
import org.alexcawl.gradle.convention.common.libs
import org.alexcawl.gradle.convention.common.toJvmTarget
import org.alexcawl.gradle.convention.common.toKotlinVersion
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

internal class JvmTargetConvention(
    override val moduleType: ModuleType,
    private val javaCompileTargetVersion: JvmTarget,
) : TargetConvention {

    override fun Project.install() {
        kotlinCompilerConfiguration {
            jvmTarget.set(javaCompileTargetVersionValue.toJvmTarget())
            languageVersion.set(libs.versions.version.common.kotlinLanguage.get().toKotlinVersion())
        }
        javaCompilerConfiguration {
            sourceCompatibility = javaCompileTargetVersionValue
            targetCompatibility = javaCompileTargetVersionValue
        }
        kotlinMultiplatformConfiguration {
            jvm {
                compilerOptions {
                    jvmTarget.set(javaCompileTargetVersion)
                }
            }
        }
    }

    internal companion object {
        internal fun Project.jvmTargetConvention(
            moduleType: ModuleType,
            javaCompileTargetVersion: JvmTarget = javaCompileTargetVersionValue.toJvmTarget(),
        ): JvmTargetConvention = JvmTargetConvention(
            moduleType = moduleType,
            javaCompileTargetVersion = javaCompileTargetVersion,
        )
    }
}
