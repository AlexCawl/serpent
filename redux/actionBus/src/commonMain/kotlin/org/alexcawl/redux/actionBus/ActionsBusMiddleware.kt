package org.alexcawl.redux.actionBus

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.middleware

internal fun <State> actionsBusMiddleware(): Middleware<State> {
    return middleware<State> { store: Store<State>, next: Dispatcher, action: Any ->
        val actionsBus: MutableSharedFlow<Any> = store.actionsBusHolder.actionsBus
        val subscriptionCount: StateFlow<Int> = actionsBus.subscriptionCount
        if (subscriptionCount.value > 0) {
            store.launch {
                // TODO do we need this, also tests?
                cancelWhenSubscriptionsZero(subscriptionCount = subscriptionCount)
                actionsBus.emit(action)
            }
        }
        next(action = action)
    }
}

private fun CoroutineScope.cancelWhenSubscriptionsZero(subscriptionCount: StateFlow<Int>) {
    if (subscriptionCount.value == 0) cancel()
    val self: CoroutineScope = this
    launch {
        subscriptionCount.first { count: Int -> count == 0 }
        self.cancel()
    }
}
