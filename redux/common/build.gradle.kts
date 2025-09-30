import org.alexcawl.gradle.convention.common.commonMainDependencies
import org.alexcawl.gradle.convention.common.commonTestDependencies

plugins {
    id("convention.kotlin.library")
}

commonMainDependencies {
    api(projects.redux.actionsBus)
    api(projects.redux.appState)
    api(projects.redux.core)
    api(projects.redux.exceptionHandler)
    api(projects.redux.logger)
    api(projects.redux.updateState)
    api(projects.redux.useCase)
    api(projects.redux.executionPause.source)
}

commonTestDependencies {
    implementation(projects.redux.executionPause.test)
}

android {
    namespace = "org.alexcawl.redux.common"
}
