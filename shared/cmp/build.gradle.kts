plugins {
    id("convention.compose.library")
}

android {
    namespace = "org.alexcawl.serpent.shared.cmp"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.shared.kmp)
            implementation(compose.material3)
        }
    }
}
