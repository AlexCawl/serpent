package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.MiddlewareDispatch
import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer

public fun <State> Middleware(dispatch: MiddlewareDispatch<State>): Middleware<State> =
    Middleware { store: Store<State> ->
        DispatchChain { next: Dispatcher ->
            Dispatcher { action: Any ->
                dispatch(store = store, next = next, action = action)
            }
        }
    }

/**
 * Creates a store enhancer that applies middleware to the dispatch method
 * of the Redux store. This is handy for a variety of tasks, such as expressing
 * asynchronous actions in a concise manner, or logging every action payload.
 *
 * Because middleware is potentially asynchronous, this should be the first
 * store enhancer in the composition chain.
 *
 * Note that each middleware will be given the `store` and `state` args
 * as named arguments.
 *
 * @param {vararg Middleware} [middlewares] The middleware chain to be applied.
 * @returns {StoreEnhancer} A store enhancer applying the middleware.
 */
public fun <State> MiddlewareApplier(
    middlewares: List<Middleware<State>>,
): StoreEnhancer<State> {
    return StoreEnhancer { storeCreator: StoreCreator<State> ->
        StoreCreator { reducer: Reducer<State>, initialState: State, enhancer: StoreEnhancer<State>? ->
            val store = storeCreator.create(
                reducer = reducer,
                initialState = initialState,
                enhancer = enhancer,
            )
            var dispatch = Dispatcher { action: Any ->
                error(
                    "Dispatching while constructing your middleware is not allowed. " +
                            "Other middleware would not be applied to this dispatch."
                )
            }
            val decoratedStore: Store<State> = object : Store<State> {
                override val coroutineContext = store.coroutineContext
                override val state = store.state
                override val dispatch: Dispatcher get() = dispatch
            }
            val originDispatch: Dispatcher = store.dispatch
            val chain: List<DispatchChain> = middlewares.map { middleware: Middleware<State> ->
                middleware.chainIn(store = decoratedStore)
            }
            dispatch = composeDispatchChain(middlewares = chain).linkWith(next = originDispatch)
            decoratedStore
        }
    }
}
