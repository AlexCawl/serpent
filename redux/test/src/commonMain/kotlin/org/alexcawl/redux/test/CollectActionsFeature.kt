package org.alexcawl.redux.test

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.alexcawl.redux.common.common.ReduxFeature
import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.CoroutineContext.Element

public fun CoroutineScope.collectedActions(): List<Any> {
    return coroutineContext.actionsCollector().collectedActions
}

public class CollectActionsFeature<State>: ReduxFeature<State> {
    override val middleware: Middleware<State> = CaptureActionsMiddleware()
    override val enhancer: StoreEnhancer<State> = CaptureActionsStoreEnhancer()
}

private class CaptureActionsStoreEnhancer<State>: StoreEnhancer<State> {

    override fun enhance(storeCreator: StoreCreator<State>): StoreCreator<State> {
        return StoreCreator { reducer, initialState, en: StoreEnhancer<State>? ->
            val store = storeCreator.create(reducer, initialState, en)
            object: Store<State> {
                override val coroutineContext = store.coroutineContext + StoreActionsCollector()
                override val state = store.state
                override val dispatch: Dispatcher = store.dispatch
            }
        }
    }
}

private class CaptureActionsMiddleware<State>: Middleware<State> {

    override fun chainIn(store: Store<State>): DispatchChain = DispatchChain { next ->
        Dispatcher { action ->
            currentCoroutineContext().actionsCollector().collectAction(action)
            next(action)
        }
    }
}

private class StoreActionsCollector: Element {

    companion object Key: CoroutineContext.Key<StoreActionsCollector>

    override val key: CoroutineContext.Key<*> get() = Key

    private val mutex = Mutex()
    private val _collectedActions = mutableListOf<Any>()

    val collectedActions: List<Any> get() = _collectedActions

    suspend fun collectAction(action: Any) {
        mutex.withLock {
            _collectedActions.add(action)
        }
    }
}

private fun CoroutineContext.actionsCollector(): StoreActionsCollector {
    return requireNotNull(this[StoreActionsCollector]) {
        "Failed to get StoreActionsCollector from $this, " +
            "may be you forgot to apply CaptureActionsStoreEnhancer to your store"
    }
}
