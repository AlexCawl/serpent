package org.alexcawl.gradle.convention.plugin.configuration

import org.alexcawl.gradle.convention.common.commonMainDependencies
import org.alexcawl.gradle.convention.common.convention.Convention
import org.alexcawl.gradle.convention.common.libs
import org.gradle.api.Project

internal class KotlinSerializationConvention : Convention {

    override fun Project.install() {
        commonMainDependencies {
            implementation(libs.libraries.common.kotlinSerializationCore)
            implementation(libs.libraries.common.kotlinSerializationJson)
        }
    }
}
