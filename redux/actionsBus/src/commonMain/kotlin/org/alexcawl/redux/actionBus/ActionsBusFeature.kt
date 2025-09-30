package org.alexcawl.redux.actionBus

import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.StoreEnhancer

public class ActionsBusFeature<State : Any> : ReduxFeature<State> {
    override val middleware: Middleware<State> = actionsBusMiddleware()
    override val enhancer: StoreEnhancer<State> = actionsBusEnhancer()
}
