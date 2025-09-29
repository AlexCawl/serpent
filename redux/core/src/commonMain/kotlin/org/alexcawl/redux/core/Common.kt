package org.alexcawl.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job

/**
 * Combines two reducers with the + operator.
 */
public operator fun <State> Reducer<State>.plus(other: Reducer<State>): Reducer<State> = { s, a ->
    other(this(s, a), a)
}

public fun <State> combineReducers(reducers: List<Reducer<State>>): Reducer<State> =
    { state, action ->
        reducers.fold(state) { s, reducer -> reducer(s, action) }
    }

public fun composeDispatchChain(middlewares: List<DispatchChain>): DispatchChain =
    DispatchChain { next: Dispatcher ->
        middlewares.foldRight(next) { chain, dispatcher -> chain.linkWith(dispatcher) }
    }

public fun <State> composeEnhancers(enhancers: List<StoreEnhancer<State>>): StoreEnhancer<State> =
    StoreEnhancer { storeCreator: StoreCreator<State> ->
        enhancers.foldRight(storeCreator) { enhancer, creator -> enhancer.enhance(creator) }
    }

public inline val <T> Store<T>.currentState: T get() = state.value

/**
 * Function that creates new [CoroutineScope], by binding parent job from [lifecycleScope]
 * and taking coroutineContext from [dispatchScope].
 */
public fun combineScopes(
    lifecycleScope: CoroutineScope,
    dispatchScope: CoroutineScope,
): CoroutineScope {
    if (lifecycleScope === dispatchScope) {
        return lifecycleScope
    }
    val job = Job(parent = lifecycleScope.coroutineContext[Job])
    return CoroutineScope(dispatchScope.coroutineContext + job)
}

@Suppress("ClassName")
public object INIT_STORE
