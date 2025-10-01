package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer

internal fun <State> composeEnhancers(
    enhancers: List<StoreEnhancer<State>>,
): StoreEnhancer<State> {
    return StoreEnhancer { storeCreator: StoreCreator<State> ->
        enhancers.foldRight<StoreEnhancer<State>, StoreCreator<State>>(initial = storeCreator) { enhancer: StoreEnhancer<State>, creator: StoreCreator<State> ->
            enhancer.enhance(storeCreator = creator)
        }
    }
}
