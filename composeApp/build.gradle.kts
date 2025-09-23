plugins {
    id("convention.application")
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }

    sourceSets {
        androidMain.dependencies {
            implementation(libs.library.android.activityCompose)
        }
        commonMain.dependencies {
            implementation(projects.shared.cmp)
        }
        commonTest.dependencies {
            implementation(libs.library.common.kotlinTest)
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
