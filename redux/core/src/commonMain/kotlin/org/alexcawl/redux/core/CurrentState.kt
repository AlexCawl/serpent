package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.Store

public inline val <T> Store<T>.currentState: T
    get() = state.value
