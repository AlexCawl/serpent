package org.alexcawl.redux.logger

import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.middleware

internal fun <State : Any> reduxLoggerMiddleware(
    tag: String,
    actionLogSerializer: ActionLogSerializer,
): Middleware<State> {
    return middleware<State>(
        dispatch = HierarchicalActionLogDispatch<State>(
            tag = tag,
            actionToString = actionLogSerializer::serialize,
        )
    )
}
