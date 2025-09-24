package org.alexcawl.gradle.convention.common.configuration

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.alexcawl.gradle.convention.common.extension.AndroidExtensions
import org.alexcawl.gradle.convention.common.extension.androidExtension
import org.gradle.api.Project

@Throws(IllegalStateException::class)
public inline fun Project.androidConfiguration(block: AndroidExtensions.() -> Unit) {
    when (val extension: AndroidExtensions? = androidExtension) {
        null -> error("Android plugin is not applied for ${project.name}")
        else -> extension.block()
    }
}

@Throws(IllegalStateException::class)
public inline fun Project.androidLibraryConfiguration(block: LibraryExtension.() -> Unit) {
    when (val libraryExtension: LibraryExtension? = androidExtension as? LibraryExtension) {
        null -> error("Android library plugin is not applied for ${project.name}")
        else -> libraryExtension.block()
    }
}

@Throws(IllegalStateException::class)
public inline fun Project.androidApplicationConfiguration(block: ApplicationExtension.() -> Unit) {
    when (val applicationExtension: ApplicationExtension? = androidExtension as? ApplicationExtension) {
        null -> error("Android application plugin is not applied for ${project.name}")
        else -> applicationExtension.block()
    }
}
