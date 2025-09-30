package org.alexcawl.redux.actionBus

import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.first
import org.alexcawl.redux.core.definition.Store

public suspend inline fun <reified Action> waitAction(): Action {
    return requireActionsBus()
        .filterIsInstance<Action>()
        .first()
}

public suspend inline fun <reified Action> waitAction(
    crossinline predicate: suspend (Action) -> Boolean,
): Action {
    return requireActionsBus()
        .filterIsInstance<Action>()
        .filter<Action>(predicate = predicate)
        .first()
}

public suspend inline fun <reified Action> Store<*>.waitAction(): Action {
    return requireActionsBus()
        .filterIsInstance<Action>()
        .first()
}

public suspend inline fun <reified Action> Store<*>.waitAction(
    crossinline predicate: suspend (Action) -> Boolean,
): Action {
    return requireActionsBus()
        .filterIsInstance<Action>()
        .filter<Action>(predicate = predicate)
        .first()
}
