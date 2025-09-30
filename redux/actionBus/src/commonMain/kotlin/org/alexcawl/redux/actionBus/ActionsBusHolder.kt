package org.alexcawl.redux.actionBus

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlin.coroutines.CoroutineContext.Element
import kotlin.coroutines.CoroutineContext.Key

internal val CoroutineScope.actionsBusHolder: ActionsBusHolder
    get() = coroutineContext[ActionsBusHolder]
        ?: error("Current context doesn't contain ActionsBusHolder in it: $this")

internal class ActionsBusHolder: Element {
    override val key: Key<*> = ActionsBusHolderKey

    val actionsBus = MutableSharedFlow<Any>()

    companion object ActionsBusHolderKey: Key<ActionsBusHolder>
}
