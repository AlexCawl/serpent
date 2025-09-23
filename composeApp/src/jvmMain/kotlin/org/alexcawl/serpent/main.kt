package org.alexcawl.serpent

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.alexcawl.serpent.shared.cmp.App

public fun main(): Unit = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "serpent",
    ) {
        App()
    }
}