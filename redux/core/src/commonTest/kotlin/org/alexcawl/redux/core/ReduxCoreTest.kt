package org.alexcawl.redux.core

import kotlinx.coroutines.test.runTest
import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Reducer
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ReduxCoreTest {

    @Test
    fun dispatching_function_as_action_throws_illegal_state_exception() = runTest {
        val store = createStore(this, testReducer, TestState())
        val functionAction = {}

        assertFailsWith(IllegalStateException::class) {
            runTest { store.dispatch(functionAction) }
        }
    }

    @Test
    fun dispatching_while_constructing_middlewares_throws_exception() = runTest {
        val middleware1: Middleware<TestState> = Middleware store@{ store ->
            runTest { store.dispatch(TestAction.Increase) }
            return@store DispatchChain dispatch@{ next ->
                return@dispatch Dispatcher { action -> next(action) }
            }
        }
        val middleware2: Middleware<TestState> = Middleware store@{ store ->
            return@store DispatchChain dispatch@{ next ->
                runTest { store.dispatch(TestAction.Increase) }
                return@dispatch Dispatcher { action -> next(action) }
            }
        }

        val applier1 = MiddlewareApplier(middlewares = listOf(middleware1))
        val applier2 = MiddlewareApplier(middlewares = listOf(middleware2))

        assertFailsWith(IllegalStateException::class) {
            createStore(this, testReducer, TestState(), applier1)
        }
        assertFailsWith(IllegalStateException::class) {
            createStore(this, testReducer, TestState(), applier2)
        }
    }

    @Test
    fun middlewares_invokes_in_right_order_from_first_to_last() = runTest {
        val callOrder = mutableListOf<String>()
        val middlewares = List(3) { i ->
            Middleware<TestState> { _, next, action ->
                callOrder.add("$i")
                next.invoke(action)
            }
        }
        val store = createStore(
            coroutineScope = this,
            reducer = testReducer,
            preloadedState = TestState(),
            enhancer = MiddlewareApplier(middlewares = middlewares)
        )

        store.dispatch(TestAction.Increase)

        assertEquals(
            expected = listOf("0", "1", "2"),
            actual = callOrder
        )
    }

    private data class TestState(val counter: Int = 0)

    private sealed class TestAction {
        data object Increase: TestAction()
        data object Decrease: TestAction()
        data class Set(val value: Int): TestAction()
    }

    private val testReducer: Reducer<TestState> = Reducer { state, action ->
        state.run {
            when (action) {
                is TestAction.Increase -> copy(counter = counter + 1)
                is TestAction.Decrease -> copy(counter = counter - 1)
                is TestAction.Set -> copy(counter = action.value)
                else -> this
            }
        }
    }
}
