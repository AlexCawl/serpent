@file:Suppress("FunctionName")

package org.alexcawl.redux.common.logger

import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer

public fun <State> ReduxLoggerEnhancer(logger: () -> RLogger): StoreEnhancer<State> {
    return StoreEnhancer { storeCreator ->
        StoreCreator { reducer, initialState, enhancer ->
            val store = storeCreator.create(reducer, initialState, enhancer)
            val loggerElement = ReduxLoggerContextElement(lazyLogger = logger)
            object: Store<State> {
                override val coroutineContext = store.coroutineContext + loggerElement
                override val state = store.state
                override val dispatch = store.dispatch
            }
        }
    }
}
