import org.alexcawl.gradle.convention.common.commonMainDependencies

plugins {
    id("convention.kotlin.library")
}

commonMainDependencies {
    implementation(projects.redux.core)
    implementation(projects.redux.useCase)
    implementation(projects.redux.updateState)
}

android {
    namespace = "org.alexcawl.redux.appState"
}
