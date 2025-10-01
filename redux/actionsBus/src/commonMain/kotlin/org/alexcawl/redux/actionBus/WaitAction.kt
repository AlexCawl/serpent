package org.alexcawl.redux.actionBus

import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.first
import org.alexcawl.redux.core.definition.Store
import kotlin.reflect.KClass

public suspend inline fun <reified Action : Any> Store<*>.waitAction(): Action {
    return waitAction(actionClass = Action::class)
}

public suspend fun <Action : Any> Store<*>.waitAction(actionClass: KClass<Action>): Action {
    return requireActionsBus()
        .filterIsInstance<Action>(klass = actionClass)
        .first()
}

public suspend inline fun <reified Action : Any> Store<*>.waitAction(
    noinline predicate: suspend (Action) -> Boolean,
): Action {
    return waitAction(actionClass = Action::class, predicate = predicate)
}

public suspend fun <Action : Any> Store<*>.waitAction(
    actionClass: KClass<Action>,
    predicate: suspend (Action) -> Boolean,
): Action {
    return requireActionsBus()
        .filterIsInstance<Action>(klass = actionClass)
        .filter<Action>(predicate = predicate)
        .first()
}
