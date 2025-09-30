package org.alexcawl.redux.actionBus

import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer

internal fun <State> actionsBusEnhancer(): StoreEnhancer<State> {
    return StoreEnhancer { storeCreator: StoreCreator<State> ->
        StoreCreator { reducer: Reducer<State>, initialState: State, enhancer: StoreEnhancer<State>? ->
            val store: Store<State> = storeCreator.create(
                reducer = reducer,
                initialState = initialState,
                enhancer = enhancer,
            )
            object : Store<State> {
                override val coroutineContext = store.coroutineContext + ActionsBusHolder()
                override val state = store.state
                override val dispatch = store.dispatch
            }
        }
    }
}
