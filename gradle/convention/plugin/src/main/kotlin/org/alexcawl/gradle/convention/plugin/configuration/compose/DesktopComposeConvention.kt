package org.alexcawl.gradle.convention.plugin.configuration.compose

import org.jetbrains.compose.desktop.application.dsl.TargetFormat

internal interface DesktopComposeConvention : ComposeConvention {
    val desktopTargetFormats: Array<TargetFormat>
}
