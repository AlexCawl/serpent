package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher

internal fun composeDispatchChain(
    middlewares: List<DispatchChain>,
): DispatchChain {
    return DispatchChain { next: Dispatcher ->
        middlewares.foldRight<DispatchChain, Dispatcher>(initial = next) { chain: DispatchChain, dispatcher: Dispatcher ->
            chain.linkWith(next = dispatcher)
        }
    }
}
