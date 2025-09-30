package org.alexcawl.redux.collectActions

import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.StoreEnhancer

public class CollectActionsFeature<State>: ReduxFeature<State> {
    override val middleware: Middleware<State> = CollectActionsMiddleware()
    override val enhancer: StoreEnhancer<State> = CollectActionsStoreEnhancer()
}

