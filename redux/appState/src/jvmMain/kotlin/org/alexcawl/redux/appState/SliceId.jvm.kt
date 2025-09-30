package org.alexcawl.redux.appState

import kotlin.reflect.KClass

internal actual val KClass<*>.getStrIdentifier: String?
    get() = qualifiedName
