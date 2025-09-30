import org.alexcawl.gradle.convention.common.commonMainDependencies

plugins {
    id("convention.kotlin.library")
}

commonMainDependencies {
    implementation(libs.libraries.common.kotlinTest)
    implementation(projects.redux.core)
    implementation(projects.redux.common)
}

android {
    namespace = "org.alexcawl.redux.test"
}
