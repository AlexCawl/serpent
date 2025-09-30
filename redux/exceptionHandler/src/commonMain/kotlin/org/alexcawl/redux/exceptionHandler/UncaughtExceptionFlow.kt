package org.alexcawl.redux.exceptionHandler

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.StateFlow
import org.alexcawl.redux.core.definition.Store

public val Store<*>.uncaughtExceptionFlow: StateFlow<Throwable?>
    get() {
        val exceptionHandler: CoroutineExceptionHandler? = coroutineContext[CoroutineExceptionHandler.Key]
        require(exceptionHandler is StoreUncaughtExceptionHandler) {
            "StoreUncaughtExceptionHandler must be registered on store context in order to get 'uncaughtExceptionFlow'."
        }
        return exceptionHandler.uncaughtExceptionFlow
    }
