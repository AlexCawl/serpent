import org.alexcawl.gradle.convention.common.commonMainDependencies

plugins {
    id("convention.kotlin.library")
}

commonMainDependencies {
    api(projects.redux.common)
    api(projects.redux.executionPause.test)
    api(projects.redux.collectActions)
}

android {
    namespace = "org.alexcawl.redux.test"
}
