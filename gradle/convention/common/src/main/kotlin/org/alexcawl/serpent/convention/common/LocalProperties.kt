package org.alexcawl.serpent.convention.common

import org.gradle.api.Project
import org.gradle.api.initialization.Settings
import java.io.File
import java.util.Properties

internal fun Properties.loadFromFile(fileProperties: File): Properties = apply {
    if (fileProperties.isFile) {
        fileProperties.inputStream().buffered().use(::load)
    }
}

public val Project.localProperties: Properties
    get() {
        val properties = Properties()
        val fileProperties = File(this.rootDir, "local.properties")
        return properties.loadFromFile(fileProperties)
    }

public val Settings.localProperties: Properties
    get() {
        val properties = Properties()
        val fileProperties = File(this.rootDir, "local.properties")
        return properties.loadFromFile(fileProperties)
    }
