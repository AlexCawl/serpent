package org.alexcawl.redux.common.common

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.alexcawl.redux.core.definition.Store
import kotlin.coroutines.AbstractCoroutineContextElement
import kotlin.coroutines.CoroutineContext

public val Store<*>.uncaughtExceptionFlow: StateFlow<Throwable?>
    get() {
        val exceptionHandler = coroutineContext[CoroutineExceptionHandler]
        require(exceptionHandler is StoreUncaughtExceptionHandler) {
            "StoreUncaughtExceptionHandler must be registered on store context inorder to get 'uncaughtExceptionFlow'."
        }
        return exceptionHandler.uncaughtExceptionFlow
    }

public interface StoreUncaughtExceptionHandler: CoroutineExceptionHandler {
    public val uncaughtExceptionFlow: StateFlow<Throwable?>
}

public fun createStoreUncaughtExceptionHandler(): StoreUncaughtExceptionHandler {
    return StoreUncaughtExceptionHandlerImpl()
}

private class StoreUncaughtExceptionHandlerImpl:
    AbstractCoroutineContextElement(CoroutineExceptionHandler),
    StoreUncaughtExceptionHandler {

    private val uncaughtFlowInternal = MutableStateFlow<Throwable?>(null)

    override val uncaughtExceptionFlow = uncaughtFlowInternal.asStateFlow()

    override fun handleException(context: CoroutineContext, exception: Throwable) {
        uncaughtFlowInternal.update { exception }
    }

    override fun toString(): String {
        return "StoreUncaughtExceptionHandler(exception = " + uncaughtFlowInternal.value.toString() + ")"
    }
}
