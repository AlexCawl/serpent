package org.alexcawl.redux.test

import org.alexcawl.redux.core.definition.Store
import kotlin.test.assertContains
import kotlin.test.assertTrue

public inline fun <reified T> Store<*>.assertActionOfTypeNotDispatched() {
    assertTrue(
        message = "Action of type ${T::class} was dispatched."
    ) {
        collectedActions().none { it is T }
    }
}

public fun Store<*>.assertActionNotDispatched(action: Any) {
    assertTrue(
        message = "Action with same params of type $action was dispatched."
    ) {
        collectedActions().none { it == action }
    }
}

public inline fun <reified T> Store<*>.assertActionOfTypeDispatched() {
    assertTrue(
        message = "Action of type ${T::class} was not dispatched."
    ) {
        collectedActions().any { it is T }
    }
}

public fun Store<*>.assertActionDispatched(action: Any) {
    assertContains(
        iterable = collectedActions(),
        element = action,
        message = "Action with same params of type $action was not dispatched."
    )
}
