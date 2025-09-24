package org.alexcawl.gradle.convention.plugin.configuration

import org.alexcawl.gradle.convention.common.androidMainDependencies
import org.alexcawl.gradle.convention.common.commonMainDependencies
import org.alexcawl.gradle.convention.common.commonTestDependencies
import org.alexcawl.gradle.convention.common.convention.Convention
import org.alexcawl.gradle.convention.common.jvmMainDependencies
import org.alexcawl.gradle.convention.common.libs
import org.gradle.api.Project

internal class KotlinCoroutinesConvention : Convention {

    override fun Project.install() {
        commonMainDependencies {
            implementation(libs.libraries.common.kotlinCoroutinesCore)
        }
        commonTestDependencies {
            implementation(libs.libraries.common.kotlinCoroutinesTest)
        }
        androidMainDependencies {
            implementation(libs.libraries.android.kotlinCoroutinesAndroid)
        }
        jvmMainDependencies {
            implementation(libs.libraries.jvm.kotlinCoroutinesSwing)
        }
    }
}
