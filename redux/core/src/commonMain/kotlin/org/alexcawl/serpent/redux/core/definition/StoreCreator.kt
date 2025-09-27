package org.alexcawl.serpent.redux.core.definition

public fun interface StoreCreator<State> {
    public fun create(
        reducer: Reducer<State>,
        initialState: State,
        enhancer: StoreEnhancer<State>?,
    ): Store<State>
}
