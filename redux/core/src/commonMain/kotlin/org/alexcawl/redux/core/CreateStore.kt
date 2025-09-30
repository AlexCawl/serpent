@file:Suppress("FunctionName", "ClassName")

package org.alexcawl.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer
import kotlin.coroutines.CoroutineContext

public fun <State> createStore(
    coroutineScope: CoroutineScope,
    reducer: Reducer<State>,
    preloadedState: State,
    enhancer: StoreEnhancer<State>? = null,
): Store<State> {
    return createStore(
        coroutineContext = coroutineScope.coroutineContext,
        reducer = reducer,
        preloadedState = preloadedState,
        enhancer = enhancer,
    )
}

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
        val originStoreCreator: StoreCreator<State> = StoreCreator { reducer: Reducer<State>, initialState: State, _: StoreEnhancer<State>? ->
            createStore<State>(
                coroutineContext = coroutineContext,
                reducer = reducer,
                preloadedState = initialState,
            )
        }
        val decoratedStoreCreator: StoreCreator<State> = enhancer.enhance(storeCreator = originStoreCreator)
        return decoratedStoreCreator.create(
            reducer = reducer,
            initialState = preloadedState,
            enhancer = null,
        )
    }

    val stateFlow: MutableStateFlow<State> = MutableStateFlow(value = preloadedState)

    fun updateState(action: Any) {
        stateFlow.update<State> { state: State ->
            reducer(state = state, action)
        }
    }

    val dispatch = Dispatcher { action: Any ->
        updateState(action = action)
        action
    }

    return object : Store<State>, CoroutineScope {
        override val coroutineContext: CoroutineContext = coroutineContext
        override val state: StateFlow<State> = stateFlow
        override val dispatch: Dispatcher = dispatch
    }.apply {
        updateState(action = InitializeReduxStoreAction)
    }
}
