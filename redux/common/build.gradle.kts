import org.alexcawl.gradle.convention.common.commonMainDependencies

plugins {
    id("convention.kotlin.library")
}

commonMainDependencies {
    implementation(projects.redux.actionBus)
    implementation(projects.redux.appState)
    implementation(projects.redux.core)
    implementation(projects.redux.exceptionHandler)
    implementation(projects.redux.logger)
    implementation(projects.redux.updateState)
    implementation(projects.redux.useCase)
}

android {
    namespace = "org.alexcawl.redux.common"
}
