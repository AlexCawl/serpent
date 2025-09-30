import org.alexcawl.gradle.convention.common.commonMainDependencies

plugins {
    id("convention.kotlin.library")
}

commonMainDependencies {
    implementation(projects.redux.core)
}

android {
    namespace = "org.alexcawl.redux.exceptionHandler"
}
