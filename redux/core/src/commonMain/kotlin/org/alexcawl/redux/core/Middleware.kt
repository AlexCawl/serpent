@file:Suppress("FunctionName")

package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.MiddlewareDispatch
import org.alexcawl.redux.core.definition.Store

public fun <State> middleware(
    dispatch: MiddlewareDispatch<State>,
): Middleware<State> {
    return Middleware { store: Store<State> ->
        DispatchChain { next: Dispatcher ->
            Dispatcher { action: Any ->
                dispatch(store = store, next = next, action = action)
            }
        }
    }
}
