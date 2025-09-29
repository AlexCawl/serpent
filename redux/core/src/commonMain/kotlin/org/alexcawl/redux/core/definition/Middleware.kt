package org.alexcawl.redux.core.definition

public fun interface Middleware<State> {
    public fun chainIn(store: Store<State>): DispatchChain
}
