package org.alexcawl.redux.collectActions

import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer

internal class CollectActionsStoreEnhancer<State>: StoreEnhancer<State> {
    override fun enhance(storeCreator: StoreCreator<State>): StoreCreator<State> {
        return StoreCreator { reducer: Reducer<State>, initialState: State, enhancer: StoreEnhancer<State>? ->
            val store: Store<State> = storeCreator.create(
                reducer = reducer,
                initialState = initialState,
                enhancer = enhancer,
            )
            object : Store<State> {
                override val coroutineContext = store.coroutineContext + ActionsCollector()
                override val state = store.state
                override val dispatch: Dispatcher = store.dispatch
            }
        }
    }
}
