package org.alexcawl.redux.exceptionHandler

public fun createStoreUncaughtExceptionHandler(): StoreUncaughtExceptionHandler {
    return StoreUncaughtExceptionHandlerImpl()
}
