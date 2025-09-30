package org.alexcawl.redux.exceptionHandler

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.StateFlow

public interface StoreUncaughtExceptionHandler: CoroutineExceptionHandler {
    public val uncaughtExceptionFlow: StateFlow<Throwable?>
}
