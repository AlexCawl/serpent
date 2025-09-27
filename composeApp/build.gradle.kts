import org.alexcawl.gradle.convention.common.androidMainDependencies
import org.alexcawl.gradle.convention.common.commonMainDependencies
import org.alexcawl.gradle.convention.common.jvmMainDependencies

plugins {
    id("convention.application")
}

android {
    namespace = "org.alexcawl.serpent"

    defaultConfig {
        applicationId = "org.alexcawl.serpent"
        versionCode = 1
        versionName = "1.0"
    }
}

compose.desktop {
    application {
        mainClass = "org.alexcawl.serpent.MainKt"

        nativeDistributions {
            packageName = "org.alexcawl.serpent"
            packageVersion = "1.0.0"
        }
    }
}

commonMainDependencies {
    implementation(projects.shared.cmp)
}

androidMainDependencies {
    implementation(libs.libraries.android.activityCompose)
}

jvmMainDependencies {
    implementation(libs.libraries.jvm.kotlinCoroutinesSwing)
    implementation("androidx.collection:collection:1.3.0")
}
