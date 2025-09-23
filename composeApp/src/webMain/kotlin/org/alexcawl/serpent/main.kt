package org.alexcawl.serpent

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import org.alexcawl.serpent.shared.cmp.App

@OptIn(ExperimentalComposeUiApi::class)
public fun main() {
    ComposeViewport {
        App()
    }
}