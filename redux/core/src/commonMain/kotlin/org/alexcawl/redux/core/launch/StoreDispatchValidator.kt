@file:Suppress("FunctionName")

package org.alexcawl.redux.core.launch

import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.middleware

public fun <State> storeDispatchValidator(): Middleware<State> {
    return middleware { _: Store<State>, next: Dispatcher, action: Any ->
        val isValidDispatchContext: Boolean = validDispatchContext() != null
        if (isValidDispatchContext) {
            next.invoke(action = action)
        } else {
            error("Actions must be dispatched only on store context.")
        }
    }
}
