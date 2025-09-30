package org.alexcawl.redux.core

import kotlinx.coroutines.CoroutineScope
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.launch.storeDispatchValidator
import org.alexcawl.redux.core.definition.StoreEnhancer

public fun <State: Any> createStoreWithFeatures(
    coroutineScope: CoroutineScope,
    allFeatures: List<ReduxFeature<State>>,
    initialState: State,
): Store<State> {
    val allReducers: List<Reducer<State>> = allFeatures.mapNotNull(ReduxFeature<State>::reducer)
    val mainReducer: Reducer<State> = composeReducers(reducers = allReducers)
    val allMiddleware: List<Middleware<State>> = buildList<Middleware<State>> {
        val dispatchValidator: Middleware<State> = storeDispatchValidator<State>()
        val allMiddlewares: List<Middleware<State>> = allFeatures.mapNotNull(ReduxFeature<State>::middleware)
        add(element = dispatchValidator)
        addAll(elements = allMiddlewares)
    }
    val allEnhancers: List<StoreEnhancer<State>> = buildList<StoreEnhancer<State>> {
        val middlewareApplier: StoreEnhancer<State> = middlewareApplier(middlewares = allMiddleware)
        val allStoreEnhancers: List<StoreEnhancer<State>> = allFeatures.mapNotNull(ReduxFeature<State>::enhancer)
        add(element = middlewareApplier)
        addAll(elements = allStoreEnhancers)
    }
    val mainStoreEnhancer: StoreEnhancer<State> = composeEnhancers(enhancers = allEnhancers)
    return createStore<State>(
        coroutineScope = coroutineScope,
        reducer = mainReducer,
        preloadedState = initialState,
        enhancer = mainStoreEnhancer,
    )
}
