package org.alexcawl.redux.logger

import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.StoreEnhancer

public class ReduxLoggerFeature<State : Any>(
    private val tag: String,
    private val reduxLogger: () -> ReduxLogger,
    private val actionToString: ((Any) -> String)? = null,
) : ReduxFeature<State> {
    override val middleware: Middleware<State> =
        reduxLoggerMiddleware(tag = tag, actionToString = actionToString)

    override val enhancer: StoreEnhancer<State>? =
        reduxLoggerEnhancer(reduxLogger = reduxLogger)
}
