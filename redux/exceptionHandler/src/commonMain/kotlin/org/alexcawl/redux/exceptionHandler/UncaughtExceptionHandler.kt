package org.alexcawl.redux.exceptionHandler

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.StateFlow

public interface UncaughtExceptionHandler: CoroutineExceptionHandler {
    public val uncaughtExceptionFlow: StateFlow<Throwable?>

    public data object Default : UncaughtExceptionHandler by DefaultUncaughtExceptionHandler()
}
