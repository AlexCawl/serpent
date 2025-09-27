package org.alexcawl.serpent.redux.core.definition

public fun interface StoreEnhancer<State> {
    public fun enhance(storeCreator: StoreCreator<State>): StoreCreator<State>
}
