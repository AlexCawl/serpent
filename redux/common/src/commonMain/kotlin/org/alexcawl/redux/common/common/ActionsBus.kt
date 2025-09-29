@file:Suppress("FunctionName")

package org.alexcawl.redux.common.common

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer
import kotlin.coroutines.CoroutineContext

public suspend inline fun <reified Action> waitAction(): Action =
    requireActionBus().filterIsInstance<Action>().first()

public suspend inline fun <reified Action> waitAction(crossinline predicate: suspend (Action) -> Boolean): Action =
    requireActionBus().filterIsInstance<Action>().filter(predicate).first()

public suspend fun requireActionBus(): Flow<Any> = currentCoroutineContext().requireActionBus()

public fun Store<*>.requireActionBus(): Flow<Any> = coroutineContext.requireActionBus()

public fun CoroutineContext.requireActionBus(): Flow<Any> =
    requireNotNull(this[ActionsBusHolder]) {
        "Action bus must be required on CoroutineContext with 'ActionsBusHolder'."
    }.actionsBus

internal fun <State> ActionsBusEnhancer(): StoreEnhancer<State> {
    return StoreEnhancer { storeCreator ->
        StoreCreator { reducer, initialState, en: StoreEnhancer<State>? ->
            val store = storeCreator.create(reducer, initialState, en)
            object : Store<State> {
                override val coroutineContext = store.coroutineContext + ActionsBusHolder()
                override val state = store.state
                override val dispatch = store.dispatch
            }
        }
    }
}

internal fun <State> ActionsBusMiddleware() = Middleware<State> { store, next, action ->
    val actionsBus = store.actionsBusHolder.actionsBus
    val subscriptionCount = actionsBus.subscriptionCount
    if (subscriptionCount.value > 0) {
        store.launch {
            // TODO do we need this, also tests?
            cancelWhenSubscriptionsZero(subscriptionCount)
            actionsBus.emit(action)
        }
    }
    next(action)
}

private fun CoroutineScope.cancelWhenSubscriptionsZero(
    subscriptionCount: StateFlow<Int>
) {
    if (subscriptionCount.value == 0) cancel()
    val self = this
    launch {
        subscriptionCount.first { count -> count == 0 }
        self.cancel()
    }
}

private val CoroutineScope.actionsBusHolder: ActionsBusHolder
    get() = coroutineContext[ActionsBusHolder]
        ?: error("Current context doesn't contain ActionsBusHolder in it: $this")

private class ActionsBusHolder: CoroutineContext.Element {

    override val key: CoroutineContext.Key<*> get() = Key

    val actionsBus = MutableSharedFlow<Any>()

    companion object Key: CoroutineContext.Key<ActionsBusHolder>
}
