package org.alexcawl.serpent.convention.common

import org.alexcawl.serpent.convention.common.configuration.kotlinMultiplatformConfiguration
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler

public fun Project.commonMainDependencies(block: KotlinDependencyHandler.() -> Unit) {
    kotlinMultiplatformConfiguration {
        sourceSets.commonMain.dependencies(block)
    }
}

public fun Project.commonTestDependencies(block: KotlinDependencyHandler.() -> Unit) {
    kotlinMultiplatformConfiguration {
        sourceSets.commonTest.dependencies(block)
    }
}

public fun Project.androidMainDependencies(block: KotlinDependencyHandler.() -> Unit) {
    kotlinMultiplatformConfiguration {
        sourceSets.androidMain.dependencies(block)
    }
}

public fun Project.androidTestDependencies(block: KotlinDependencyHandler.() -> Unit) {
    kotlinMultiplatformConfiguration {
        sourceSets.androidInstrumentedTest.dependencies(block)
    }
}

public fun Project.jvmMainDependencies(block: KotlinDependencyHandler.() -> Unit) {
    kotlinMultiplatformConfiguration {
        sourceSets.jvmMain.dependencies(block)
    }
}

public fun Project.jvmTestDependencies(block: KotlinDependencyHandler.() -> Unit) {
    kotlinMultiplatformConfiguration {
        sourceSets.jvmTest.dependencies(block)
    }
}
