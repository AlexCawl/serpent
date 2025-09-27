package org.alexcawl.serpent.redux.core.definition

public fun interface DispatchChain {
    public fun linkWith(next: Dispatcher): Dispatcher
}
