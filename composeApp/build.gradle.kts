import org.alexcawl.gradle.convention.common.jvmMainDependencies

plugins {
    id("convention.application")
}

kotlin {
    sourceSets {
        androidMain.dependencies {
            implementation(libs.libraries.android.activityCompose)
        }
        commonMain.dependencies {
            implementation(projects.shared.cmp)
        }
    }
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

jvmMainDependencies {
    implementation(libs.libraries.jvm.kotlinCoroutinesSwing)
    implementation("androidx.collection:collection:1.3.0")
}
