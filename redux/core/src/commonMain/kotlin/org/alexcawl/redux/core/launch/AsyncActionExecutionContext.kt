package org.alexcawl.redux.core.launch

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.CoroutineContext.Element

public data class AsyncActionExecutionContext(public val index: Int) : Element {
    override val key: CoroutineContext.Key<*> = Key

    public companion object Key : CoroutineContext.Key<AsyncActionExecutionContext>

    override fun toString(): String = "AsyncActionExecutionContext(index=$index)"
}

public inline val CoroutineScope.asyncActionExecutionContext: AsyncActionExecutionContext?
    get() = coroutineContext.asyncActionExecutionContext

public inline val CoroutineContext.asyncActionExecutionContext: AsyncActionExecutionContext?
    get() = this[AsyncActionExecutionContext]

public suspend inline fun asyncActionExecutionContext(): AsyncActionExecutionContext? {
    return currentCoroutineContext().asyncActionExecutionContext
}
