package org.alexcawl.redux.logger

import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.middleware

public fun <State> reduxLoggerMiddleware(
    tag: String,
    actionToString: (Any) -> String = { action: Any -> "[$action]" },
): Middleware<State> {
    return middleware(
        dispatch = HierarchicalActionLogDispatch<State>(
            tag = tag,
            actionToString = actionToString,
        )
    )
}
