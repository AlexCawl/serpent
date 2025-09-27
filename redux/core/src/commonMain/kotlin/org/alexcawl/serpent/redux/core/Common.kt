package org.alexcawl.serpent.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import org.alexcawl.serpent.redux.core.definition.DispatchChain
import org.alexcawl.serpent.redux.core.definition.Dispatcher
import org.alexcawl.serpent.redux.core.definition.Reducer
import org.alexcawl.serpent.redux.core.definition.Store
import org.alexcawl.serpent.redux.core.definition.StoreCreator
import org.alexcawl.serpent.redux.core.definition.StoreEnhancer

/**
 * Combines two reducers with the + operator.
 */
public operator fun <State> Reducer<State>.plus(other: Reducer<State>): Reducer<State> =
    Reducer<State> { state: State, action: Any ->
        other(state = this(state, action), action)
    }

public fun <State> combineReducers(reducers: List<Reducer<State>>): Reducer<State> =
    Reducer<State> { state: State, action: Any ->
        reducers.fold(initial = state) { state: State, reducer: Reducer<State> ->
            reducer(
                state = state,
                action = action,
            )
        }
    }

public fun composeDispatchChain(middlewares: List<DispatchChain>): DispatchChain =
    DispatchChain { next: Dispatcher ->
        middlewares.foldRight(next) { chain, dispatcher -> chain.linkWith(dispatcher) }
    }

public fun <State> composeEnhancers(enhancers: List<StoreEnhancer<State>>): StoreEnhancer<State> =
    StoreEnhancer { storeCreator: StoreCreator<State> ->
        enhancers.foldRight(storeCreator) { enhancer, creator -> enhancer.enhance(creator) }
    }

public inline val <T> Store<T>.currentState: T
    get() = state.value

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
