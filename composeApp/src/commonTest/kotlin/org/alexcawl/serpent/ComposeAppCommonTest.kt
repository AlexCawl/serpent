package org.alexcawl.serpent

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import org.alexcawl.serpent.shared.cmp.App
import kotlin.test.Test
import kotlin.test.assertEquals

class ComposeAppCommonTest {

    @Test
    fun example() {
        assertEquals(3, 1 + 2)
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun a() {
        runComposeUiTest {
            setContent {
                App()
            }
            onNodeWithText("Click me!").assertExists()
        }
    }
}