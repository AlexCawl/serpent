package org.alexcawl.redux.exceptionHandler

import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.definition.StoreEnhancer

public class StoreUncaughtExceptionHandlerFeature<State>(
    storeUncaughtExceptionHandler: (() -> StoreUncaughtExceptionHandler)? = null,
) : ReduxFeature<State> {
    override val enhancer: StoreEnhancer<State> =
        storeUncaughtExceptionHandlerEnhancer(storeUncaughtExceptionHandler = storeUncaughtExceptionHandler)
}
