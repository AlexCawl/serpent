@file:Suppress("UnstableApiUsage")
@file:OptIn(ExperimentalKotlinGradlePluginApi::class)

package org.alexcawl.serpent.convention.plugin.configuration

import com.android.build.api.dsl.ManagedVirtualDevice
import org.alexcawl.serpent.convention.common.buildToolsVersionValue
import org.alexcawl.serpent.convention.common.compileSdkValue
import org.alexcawl.serpent.convention.common.configuration.androidApplicationConfiguration
import org.alexcawl.serpent.convention.common.configuration.androidConfiguration
import org.alexcawl.serpent.convention.common.configuration.androidLibraryConfiguration
import org.alexcawl.serpent.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.serpent.convention.common.javaCompileTargetVersionValue
import org.alexcawl.serpent.convention.common.minSdkValue
import org.alexcawl.serpent.convention.common.ndkVersionValue
import org.alexcawl.serpent.convention.common.projectVersionCodeValue
import org.alexcawl.serpent.convention.common.projectVersionNameValue
import org.alexcawl.serpent.convention.common.targetSdkValue
import org.alexcawl.serpent.convention.common.toJavaVersion
import org.alexcawl.serpent.convention.common.toJvmTarget
import org.gradle.api.Project
import org.gradle.kotlin.dsl.maybeCreate
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSetTree

internal class AndroidConfigurationPlugin : ConfigurationPlugin() {
    override fun Project.execute() {
        val moduleName: String = this.name
        androidConfiguration {
            namespace = moduleName
            compileSdk = compileSdkValue
            ndkVersion = ndkVersionValue

            buildFeatures {
                viewBinding = false
                buildConfig = false
            }

            defaultConfig {
                minSdk = minSdkValue
                buildToolsVersion = buildToolsVersionValue
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            }

            lint {
                targetSdk = targetSdkValue
                lintConfig = rootProject.file("lint.xml")
                checkAllWarnings = true
                warningsAsErrors = true
            }

            packaging {
                resources {
                    excludes += "/META-INF/{AL2.0,LGPL2.1}"
                }
            }

            sourceSets {
                named("main").configure {
                    java.srcDir("src/main/kotlin")
                }
            }

            compileOptions {
                sourceCompatibility = javaCompileTargetVersionValue.toJavaVersion()
                targetCompatibility = javaCompileTargetVersionValue.toJavaVersion()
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

        androidLibraryConfiguration {
            // Configure android library
        }

        androidApplicationConfiguration {
            defaultConfig {
                versionCode = projectVersionCodeValue
                versionName = projectVersionNameValue
            }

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

        kotlinMultiplatformConfiguration {
            androidTarget {
                compilerOptions {
                    jvmTarget.set(javaCompileTargetVersionValue.toJvmTarget())
                }
                instrumentedTestVariant.sourceSetTree.set(KotlinSourceSetTree.test)
            }
        }
    }
}
