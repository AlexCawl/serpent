plugins {
    `kotlin-dsl`
}

kotlin {
    explicitApi()
}

dependencies {
    // Common plugins
    implementation(libs.gradleplugin.kotlinMultiplatform)
    implementation(libs.gradleplugin.composeMultiplatform)
    implementation(libs.gradleplugin.composeCompiler)
    implementation(libs.gradleplugin.kotlinSerialization)

    // Android plugins
    implementation(libs.gradleplugin.android)

    // Jvm plugins
    implementation(libs.gradleplugin.kotlinJvm)

    // Utility plugins
    implementation(libs.gradleplugin.detekt)

    // Workaround for version catalog working inside precompiled scripts
    // Issue - https://github.com/gradle/gradle/issues/15383
    implementation(files(libs.javaClass.superclass.protectionDomain.codeSource.location))

    // Another modules
    implementation(project(":common"))
}

gradlePlugin {
    plugins {
        register("convention.kotlin.library") {
            id = "convention.kotlin.library"
            implementationClass = "org.alexcawl.serpent.convention.plugin.module.external.KotlinLibraryPlugin"
        }
        register("convention.compose.library") {
            id = "convention.compose.library"
            implementationClass = "org.alexcawl.serpent.convention.plugin.module.external.ComposeLibraryPlugin"
        }
        register("convention.application") {
            id = "convention.application"
            implementationClass = "org.alexcawl.serpent.convention.plugin.module.external.ApplicationPlugin"
        }
    }
}
