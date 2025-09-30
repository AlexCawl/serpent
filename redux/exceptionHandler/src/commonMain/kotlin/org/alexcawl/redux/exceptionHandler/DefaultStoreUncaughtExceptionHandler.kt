package org.alexcawl.redux.exceptionHandler

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.coroutines.AbstractCoroutineContextElement
import kotlin.coroutines.CoroutineContext

internal class DefaultStoreUncaughtExceptionHandler:
    AbstractCoroutineContextElement(key = CoroutineExceptionHandler.Key),
    StoreUncaughtExceptionHandler {

    private val uncaughtFlowInternal: MutableStateFlow<Throwable?> =
        MutableStateFlow<Throwable?>(value = null)

    override val uncaughtExceptionFlow: StateFlow<Throwable?> =
        uncaughtFlowInternal.asStateFlow()

    override fun handleException(context: CoroutineContext, exception: Throwable) {
        uncaughtFlowInternal.update { exception }
    }

    override fun toString(): String {
        return "StoreUncaughtExceptionHandler(exception = " + uncaughtFlowInternal.value.toString() + ")"
    }
}
