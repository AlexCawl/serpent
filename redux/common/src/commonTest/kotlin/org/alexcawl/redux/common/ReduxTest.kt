package org.alexcawl.redux.common

import kotlinx.coroutines.test.runTest
import org.alexcawl.redux.actionBus.waitAction
import org.alexcawl.redux.appState.AppState
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.launch.launchAction
import org.alexcawl.redux.logger.ReduxLogger
import kotlin.coroutines.ContinuationInterceptor
import kotlin.test.Test
import kotlin.test.assertEquals

class ReduxTest {
    @Test
    fun test() = runTest {
        val store: Store<AppState> = createAppStore(
            appFeatures = listOf(),
            initialState = AppState.create(),
            reduxLogger = { reduxLogger },
            dispatcher = coroutineContext[ContinuationInterceptor]!!,
        )
        store.launchAction(SomeAction("Hello world!"))
        val action = store.waitAction<SomeAction>()
        assertEquals(
            expected = "Hello world!",
            actual = action.message,
        )
    }

    data class SomeAction(val message: String)

    val reduxLogger = object : ReduxLogger {
        override fun log(
            level: ReduxLogger.Level,
            tag: String,
            msg: String,
            params: Map<String, Any>?
        ) {
            println("$level $tag $msg")
        }
    }
}
