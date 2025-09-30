package org.alexcawl.redux.core.launch

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.CoroutineContext.Element
import kotlin.coroutines.CoroutineContext.Key

internal data object ValidDispatchContext : Element, Key<ValidDispatchContext> {
    override val key: Key<*> = ValidDispatchContext
}

internal inline val CoroutineScope.validDispatchContext: ValidDispatchContext?
    get() = coroutineContext.validDispatchContext

internal inline val CoroutineContext.validDispatchContext: ValidDispatchContext?
    get() = this[ValidDispatchContext]

internal suspend inline fun validDispatchContext(): ValidDispatchContext? {
    return currentCoroutineContext().validDispatchContext
}
