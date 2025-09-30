package org.alexcawl.redux.appState

import kotlin.reflect.KClass

public fun KClass<*>.asSliceId(): String = requireNotNull(value = getStrIdentifier) {
    "State class must have non null 'qualifiedName'. May be your state class is local or anonymous."
}

/**
 * Resolve state slice id by its type. You must register your slice to key mappings in [AppState.slicesIds]
 * on first state init.
 */
public fun AppState.getSliceIdFor(sliceType: KClass<*>): String {
    return slicesIds[sliceType] ?: sliceType.asSliceId()
}

/**
 * [KClass.qualifiedName] in jvm, and [KClass.simpleName] in web (because in js we don't have 'qualifiedName' reflection api).
 */
internal expect val KClass<*>.getStrIdentifier: String?
