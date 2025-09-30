@file:Suppress("UnstableApiUsage")

rootProject.name = "serpent"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    includeBuild("gradle/convention")
    repositories {
        gradlePluginPortal()
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        maven(url = "https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        maven(url = "https://maven.pkg.jetbrains.space/public/p/compose/dev")
        maven(url = "https://androidx.dev/storage/compose-compiler/repository/")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include(":composeApp")
include(":shared:kmp")
include(":shared:cmp")

include(":redux:core")
include(":redux:logger")
include(":redux:actionsBus")
include(":redux:useCase")
include(":redux:updateState")
include(":redux:exceptionHandler")
include(":redux:appState")
include(":redux:executionPause:source")
include(":redux:executionPause:test")
include(":redux:collectActions")
include(":redux:common")
include(":redux:test")
