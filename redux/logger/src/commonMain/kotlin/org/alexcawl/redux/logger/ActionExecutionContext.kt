package org.alexcawl.redux.logger

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.CoroutineContext.Element
import kotlin.coroutines.CoroutineContext.Key

internal data class ActionExecutionContext(
    val actionCallStackDepth: Int,
    val parentIndex: Int?,
) : Element {

    override val key: Key<*> = ActionExecutionContextKey

    companion object ActionExecutionContextKey : Key<ActionExecutionContext>
}

internal inline val CoroutineScope.actionExecutionContext: ActionExecutionContext?
    get() = coroutineContext.actionExecutionContext

internal inline val CoroutineContext.actionExecutionContext: ActionExecutionContext?
    get() = this[ActionExecutionContext]

internal suspend inline fun actionExecutionContext(): ActionExecutionContext? {
    return currentCoroutineContext().actionExecutionContext
}
