@file:Suppress("FunctionName", "ClassName")

package org.alexcawl.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlin.coroutines.CoroutineContext

public fun <State> createStore(
    coroutineScope: CoroutineScope,
    reducer: Reducer<State>,
    preloadedState: State,
    enhancer: StoreEnhancer<State>? = null,
): Store<State> = createStore(
    coroutineContext = coroutineScope.coroutineContext,
    reducer = reducer,
    preloadedState = preloadedState,
    enhancer = enhancer
)

public fun <State> createStore(
    coroutineContext: CoroutineContext,
    reducer: Reducer<State>,
    preloadedState: State,
    enhancer: StoreEnhancer<State>? = null,
): Store<State> {
    check(coroutineContext[Job] != null) {
        "Store coroutineContext must contain Job int it."
    }
    if (enhancer != null) {
        val originStoreCreator: StoreCreator<State> = StoreCreator { r, initialState, _ ->
            createStore(coroutineContext, r, initialState)
        }
        val decoratedStoreCreator = enhancer.enhance(originStoreCreator)
        return decoratedStoreCreator.invoke(reducer, preloadedState, null)
    }

    val stateFlow = MutableStateFlow(preloadedState)

    fun updateState(action: Any) {
        stateFlow.update { state -> reducer(state, action) }
    }

    val dispatch = Dispatcher { action ->
        updateState(action)
        action
    }

    return object : Store<State>, CoroutineScope {
        override val coroutineContext: CoroutineContext = coroutineContext
        override val state: StateFlow<State> = stateFlow
        override val dispatch: Dispatcher = dispatch
    }.apply { updateState(INIT_STORE) }
}
