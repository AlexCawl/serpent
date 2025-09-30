package org.alexcawl.redux.exceptionHandler

import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer

internal fun <State> storeUncaughtExceptionHandlerEnhancer(
    storeUncaughtExceptionHandler: (() -> StoreUncaughtExceptionHandler)? = null,
): StoreEnhancer<State> {
    return StoreEnhancer { storeCreator: StoreCreator<State> ->
        StoreCreator { reducer: Reducer<State>, initialState: State, enhancer: StoreEnhancer<State>? ->
            val store: Store<State> = storeCreator.create(
                reducer = reducer,
                initialState = initialState,
                enhancer = enhancer,
            )
            val exceptionHandler: StoreUncaughtExceptionHandler = storeUncaughtExceptionHandler
                ?.invoke()
                ?: DefaultStoreUncaughtExceptionHandler()
            object : Store<State> {
                override val coroutineContext = store.coroutineContext + exceptionHandler
                override val state = store.state
                override val dispatch = store.dispatch
            }
        }
    }
}
