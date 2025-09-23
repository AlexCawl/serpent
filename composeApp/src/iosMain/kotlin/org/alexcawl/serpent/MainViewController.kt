package org.alexcawl.serpent

import androidx.compose.ui.window.ComposeUIViewController
import org.alexcawl.serpent.shared.cmp.App
import platform.UIKit.UIViewController

public fun MainViewController(): UIViewController = ComposeUIViewController { App() }
