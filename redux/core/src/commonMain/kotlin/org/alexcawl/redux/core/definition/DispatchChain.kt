package org.alexcawl.redux.core.definition

public fun interface DispatchChain {
    public fun linkWith(next: Dispatcher): Dispatcher
}
