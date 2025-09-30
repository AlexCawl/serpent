package org.alexcawl.redux.collectActions

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.CoroutineContext.Element
import kotlin.coroutines.CoroutineContext.Key

internal class ActionsCollector: Element {

    companion object ActionsCollectorKey: Key<ActionsCollector>

    override val key: Key<*> = ActionsCollectorKey

    private val mutex = Mutex()
    private val _collectedActions = mutableListOf<Any>()

    val collectedActions: List<Any>
        get() = _collectedActions

    suspend fun collectAction(action: Any) {
        mutex.withLock {
            _collectedActions.add(action)
        }
    }
}

internal fun CoroutineContext.actionsCollector(): ActionsCollector {
    return requireNotNull(this[ActionsCollector]) {
        "Failed to get StoreActionsCollector from $this, " +
                "may be you forgot to apply CaptureActionsStoreEnhancer to your store"
    }
}
