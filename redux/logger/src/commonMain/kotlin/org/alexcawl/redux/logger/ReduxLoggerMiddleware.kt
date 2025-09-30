package org.alexcawl.redux.logger

import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.middleware

internal fun <State : Any> reduxLoggerMiddleware(
    tag: String,
    actionToString: ((Any) -> String)? = null,
): Middleware<State> {
    return middleware<State>(
        dispatch = when (actionToString) {
            null -> HierarchicalActionLogDispatch<State>(tag = tag)
            else -> HierarchicalActionLogDispatch<State>(tag = tag, actionToString = actionToString)
        }
    )
}
