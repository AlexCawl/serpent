package org.alexcawl.redux.common.common

import kotlinx.coroutines.CoroutineScope
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.MiddlewareApplier
import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.StoreDispatchValidator
import org.alexcawl.redux.core.definition.StoreEnhancer
import org.alexcawl.redux.core.combineReducers
import org.alexcawl.redux.core.composeEnhancers
import org.alexcawl.redux.core.createStore

public fun <State: Any> createStoreWithFeatures(
    coroutineScope: CoroutineScope,
    allFeatures: Iterable<ReduxFeature<State>>,
    initialState: State,
): Store<State> {
    val allReducers: List<Reducer<State>> =
        listOf(UpdateStateActionReducer<State>()) + allFeatures.mapNotNull { it.reducer }

    val mainReducer = combineReducers(allReducers)

    val allMiddleware = mutableListOf<Middleware<State>>().apply {
        val dispatchValidator = StoreDispatchValidator<State>()
        val actionsBus = ActionsBusMiddleware<State>()
        val all = allFeatures.mapNotNull { it.middleware }
        add(dispatchValidator)
        add(actionsBus)
        addAll(all)
    }

    val allEnhancers = mutableListOf<StoreEnhancer<State>>().apply {
        val middlewareApplier = MiddlewareApplier(allMiddleware)
        val actionsBusEnhancer = ActionsBusEnhancer<State>()
        val allStoreEnhancers = allFeatures.mapNotNull { it.enhancer }
        add(middlewareApplier)
        add(actionsBusEnhancer)
        addAll(allStoreEnhancers)
    }

    val mainStoreEnhancer = composeEnhancers(enhancers = allEnhancers)

    return createStore(
        coroutineScope = coroutineScope,
        reducer = mainReducer,
        preloadedState = initialState,
        enhancer = mainStoreEnhancer
    )
}
