@file:Suppress("FunctionName")

package org.alexcawl.redux.logger

import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer

internal fun <State : Any> reduxLoggerEnhancer(reduxLogger: () -> ReduxLogger): StoreEnhancer<State> {
    return StoreEnhancer { storeCreator: StoreCreator<State> ->
        StoreCreator { reducer: Reducer<State>, initialState: State, enhancer: StoreEnhancer<State>? ->
            val store: Store<State> = storeCreator.create(
                reducer = reducer,
                initialState = initialState,
                enhancer = enhancer,
            )
            val reduxLoggerContext = ReduxLoggerContext(reduxLogger = reduxLogger)
            object: Store<State> {
                override val coroutineContext = store.coroutineContext + reduxLoggerContext
                override val state = store.state
                override val dispatch = store.dispatch
            }
        }
    }
}
