package org.alexcawl.serpent.convention.common.configuration

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.alexcawl.serpent.convention.common.extension.AndroidExtensions
import org.alexcawl.serpent.convention.common.extension.androidExtension
import org.gradle.api.Project

public inline fun Project.androidConfiguration(block: AndroidExtensions.() -> Unit) {
    when (val extension: AndroidExtensions? = androidExtension) {
        null -> logger.warn("Android plugin is not applied for ${project.name}")
        else -> extension.block()
    }
}

public inline fun Project.androidLibraryConfiguration(block: LibraryExtension.() -> Unit) {
    when (val extension: AndroidExtensions? = androidExtension) {
        null -> logger.warn("Android library plugin is not applied for ${project.name}")
        else -> when (val libraryExtension: LibraryExtension? = extension as? LibraryExtension) {
            null -> Unit
            else -> libraryExtension.block()
        }
    }
}

public inline fun Project.androidApplicationConfiguration(block: ApplicationExtension.() -> Unit) {
    when (val extension: AndroidExtensions? = androidExtension) {
        null -> logger.warn("Android application plugin is not applied for ${project.name}")
        else -> when (val applicationExtension: ApplicationExtension? =
            extension as? ApplicationExtension) {
            null -> Unit
            else -> applicationExtension.block()
        }
    }
}
