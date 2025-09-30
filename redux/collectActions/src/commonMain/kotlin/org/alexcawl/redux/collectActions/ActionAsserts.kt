package org.alexcawl.redux.collectActions

import org.alexcawl.redux.core.definition.Store
import kotlin.reflect.KClass
import kotlin.test.assertContains
import kotlin.test.assertTrue

public inline fun <reified T> Store<*>.assertActionOfTypeNotDispatched() {
    assertActionOfTypeNotDispatched(actionClass = T::class)
}

public fun Store<*>.assertActionOfTypeNotDispatched(actionClass: KClass<*>) {
    assertTrue(
        message = "Action of type $actionClass was dispatched."
    ) {
        collectedActions().none { actionClass.isInstance(value = it) }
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
    assertActionOfTypeNotDispatched(actionClass = T::class)
}

public fun Store<*>.assertActionOfTypeDispatched(actionClass: KClass<*>) {
    assertTrue(
        message = "Action of type $actionClass was not dispatched."
    ) {
        collectedActions().any { actionClass.isInstance(value = it) }
    }
}

public fun Store<*>.assertActionDispatched(action: Any) {
    assertContains(
        iterable = collectedActions(),
        element = action,
        message = "Action with same params of type $action was not dispatched."
    )
}
