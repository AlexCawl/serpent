package org.alexcawl.serpent.convention.plugin.configuration

import org.alexcawl.serpent.convention.common.configuration.javaCompilerConfiguration
import org.alexcawl.serpent.convention.common.configuration.jvmConfiguration
import org.alexcawl.serpent.convention.common.configuration.kotlinCompilerConfiguration
import org.alexcawl.serpent.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.serpent.convention.common.javaCompileTargetVersionValue
import org.alexcawl.serpent.convention.common.kotlinJvmToolchainVersionValue
import org.alexcawl.serpent.convention.common.kotlinLanguageVersionValue
import org.alexcawl.serpent.convention.common.toJavaLanguageVersion
import org.alexcawl.serpent.convention.common.toJvmTarget
import org.alexcawl.serpent.convention.common.toKotlinVersion
import org.gradle.api.Project

internal class JvmConfigurationPlugin : ConfigurationPlugin() {
    override fun Project.execute() {
        kotlinCompilerConfiguration {
            jvmTarget.set(javaCompileTargetVersionValue.toJvmTarget())
            languageVersion.set(kotlinLanguageVersionValue.toKotlinVersion())
        }
        javaCompilerConfiguration {
            sourceCompatibility = javaCompileTargetVersionValue
            targetCompatibility = javaCompileTargetVersionValue
        }
        jvmConfiguration {
            compilerOptions {
                jvmTarget.set(javaCompileTargetVersionValue.toJvmTarget())
            }
            jvmToolchain {
                languageVersion.set(kotlinJvmToolchainVersionValue.toJavaLanguageVersion())
            }
        }
        kotlinMultiplatformConfiguration {
            jvm()
        }
    }
}
