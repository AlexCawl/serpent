package org.alexcawl.redux.common.common

import org.alexcawl.redux.core.Middleware
import org.alexcawl.redux.core.Reducer
import org.alexcawl.redux.core.StoreEnhancer

public interface ReduxFeature<State> {
    public val reducer: Reducer<State>? get() = null
    public val middleware: Middleware<State>? get() = null
    public val enhancer: StoreEnhancer<State>? get() = null
}
