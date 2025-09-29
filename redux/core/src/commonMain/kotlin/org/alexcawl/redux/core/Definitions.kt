package org.alexcawl.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow

public fun interface StoreCreator<State> {

    public operator fun invoke(
        reducer: Reducer<State>,
        initialState: State,
        enhancer: StoreEnhancer<State>?,
    ): Store<State>
}

public fun interface StoreEnhancer<State> {
    public fun enhance(storeCreator: StoreCreator<State>): StoreCreator<State>
}

public fun interface DispatchChain {
    public fun linkWith(next: Dispatcher): Dispatcher
}

public fun interface Middleware<State> {
    public fun chainIn(store: Store<State>): DispatchChain
}

public typealias Reducer<State> = (state: State, action: Any) -> State

public fun interface Dispatcher {
    public suspend operator fun invoke(action: Any): Any
}

public interface Store<State>: CoroutineScope {
    public val state: StateFlow<State>
    public val dispatch: Dispatcher
}
