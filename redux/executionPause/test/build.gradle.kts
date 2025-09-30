import org.alexcawl.gradle.convention.common.commonMainDependencies

plugins {
    id("convention.kotlin.library")
}

commonMainDependencies {
    implementation(projects.redux.core)
    implementation(projects.redux.executionPause.source)
}

android {
    namespace = "org.alexcawl.redux.executionPause"
}
