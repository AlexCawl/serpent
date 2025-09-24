@file:Suppress("UnstableApiUsage")
@file:OptIn(ExperimentalKotlinGradlePluginApi::class)

package org.alexcawl.gradle.convention.plugin.configuration.target

import com.android.build.api.dsl.ManagedVirtualDevice
import org.alexcawl.gradle.convention.common.buildToolsVersionValue
import org.alexcawl.gradle.convention.common.compileSdkValue
import org.alexcawl.gradle.convention.common.configuration.androidApplicationConfiguration
import org.alexcawl.gradle.convention.common.configuration.androidConfiguration
import org.alexcawl.gradle.convention.common.configuration.androidLibraryConfiguration
import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.common.javaCompileTargetVersionValue
import org.alexcawl.gradle.convention.common.minSdkValue
import org.alexcawl.gradle.convention.common.ndkVersionValue
import org.alexcawl.gradle.convention.common.targetSdkValue
import org.alexcawl.gradle.convention.common.toJavaVersion
import org.alexcawl.gradle.convention.common.toJvmTarget
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.kotlin.dsl.maybeCreate
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.io.File

internal class AndroidTargetConvention private constructor(
    override val moduleType: ModuleType,
    private val compileSdkConvention: Int,
    private val ndkVersionConvention: String,
    private val minSdkConvention: Int,
    private val buildToolsVersionConvention: String,
    private val targetSdkConvention: Int,
    private val lintConfigConvention: File,
    private val sourceCompatibilityConvention: JavaVersion,
    private val targetCompatibilityConvention: JavaVersion,
    private val javaCompileTargetConvention: JvmTarget,
) : TargetConvention {

    override fun Project.install() {
        commonConvention()
        when (moduleType) {
            ModuleType.LIBRARY -> libraryConvention()
            ModuleType.APPLICATION -> applicationConvention()
        }
        kotlinMultiplatformConvention()
    }

    private fun Project.commonConvention() {
        androidConfiguration {
            compileSdk = compileSdkConvention
            ndkVersion = ndkVersionConvention

            buildFeatures {
                viewBinding = false
                buildConfig = false
            }

            defaultConfig {
                minSdk = minSdkConvention
                buildToolsVersion = buildToolsVersionConvention
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            }

            lint {
                targetSdk = targetSdkConvention
                lintConfig = lintConfigConvention
                checkAllWarnings = true
                warningsAsErrors = true
            }

            packaging {
                resources {
                    excludes += "/META-INF/{AL2.0,LGPL2.1}"
                }
            }

            compileOptions {
                sourceCompatibility = sourceCompatibilityConvention
                targetCompatibility = targetCompatibilityConvention
            }

            //https://developer.android.com/studio/test/gradle-managed-devices
            testOptions {
                managedDevices.allDevices
                    .maybeCreate<ManagedVirtualDevice>(name = "pixel5")
                    .apply {
                        device = "Pixel 5"
                        apiLevel = targetSdkValue
                        systemImageSource = "aosp"
                    }
            }
        }
    }

    private fun Project.libraryConvention() {
        androidLibraryConfiguration {
            buildTypes {
                debug {
                    isMinifyEnabled = false
                }

                release {
                    isMinifyEnabled = true
                    multiDexEnabled = true
                    proguardFiles(
                        getDefaultProguardFile(name = "proguard-android-optimize.txt"),
                        "proguard-rules.pro"
                    )
                }
            }
        }
    }

    private fun Project.applicationConvention() {
        androidApplicationConfiguration {
            buildTypes {
                debug {
                    isMinifyEnabled = false
                    isDebuggable = true
                    applicationIdSuffix = ".debug"
                }

                release {
                    isMinifyEnabled = true
                    multiDexEnabled = true
                    isShrinkResources = true
                    proguardFiles(
                        getDefaultProguardFile(name = "proguard-android-optimize.txt"),
                        "proguard-rules.pro"
                    )
                }
            }
        }
    }

    private fun Project.kotlinMultiplatformConvention() {
        kotlinMultiplatformConfiguration {
            androidTarget {
                compilerOptions {
                    jvmTarget.set(javaCompileTargetConvention)
                }
            }
        }
    }

    internal companion object {
        internal fun Project.androidTargetConvention(
            moduleType: ModuleType,
            compileSdk: Int = compileSdkValue,
            ndkVersion: String = ndkVersionValue,
            minSdk: Int = minSdkValue,
            buildToolsVersion: String = buildToolsVersionValue,
            targetSdk: Int = targetSdkValue,
            lintConfig: File = rootProject.file("lint.xml"),
            sourceCompatibility: JavaVersion = javaCompileTargetVersionValue.toJavaVersion(),
            targetCompatibility: JavaVersion = javaCompileTargetVersionValue.toJavaVersion(),
            javaCompileTargetVersion: JvmTarget = javaCompileTargetVersionValue.toJvmTarget(),
        ): AndroidTargetConvention = AndroidTargetConvention(
            moduleType = moduleType,
            compileSdkConvention = compileSdk,
            ndkVersionConvention = ndkVersion,
            minSdkConvention = minSdk,
            buildToolsVersionConvention = buildToolsVersion,
            targetSdkConvention = targetSdk,
            lintConfigConvention = lintConfig,
            sourceCompatibilityConvention = sourceCompatibility,
            targetCompatibilityConvention = targetCompatibility,
            javaCompileTargetConvention = javaCompileTargetVersion,
        )
    }
}
