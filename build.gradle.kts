plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.plugin.androidApplication) apply false
    alias(libs.plugins.plugin.androidLibrary) apply false
    alias(libs.plugins.plugin.composeMultiplatform) apply false
    alias(libs.plugins.plugin.composeCompiler) apply false
    alias(libs.plugins.plugin.kotlinMultiplatform) apply false
}