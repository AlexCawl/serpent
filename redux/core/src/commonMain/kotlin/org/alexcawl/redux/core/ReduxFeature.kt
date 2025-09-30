package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.definition.StoreEnhancer

public interface ReduxFeature<State> {
    public val reducer: Reducer<State>?
        get() = null

    public val middleware: Middleware<State>?
        get() = null

    public val enhancer: StoreEnhancer<State>?
        get() = null
}
