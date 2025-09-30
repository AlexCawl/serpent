package org.alexcawl.redux.exceptionHandler

import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.definition.StoreEnhancer

public class UncaughtExceptionHandlerFeature<State>(
    uncaughtExceptionHandler: UncaughtExceptionHandler,
) : ReduxFeature<State> {
    override val enhancer: StoreEnhancer<State> =
        uncaughtExceptionHandlerEnhancer(uncaughtExceptionHandler = uncaughtExceptionHandler)
}
