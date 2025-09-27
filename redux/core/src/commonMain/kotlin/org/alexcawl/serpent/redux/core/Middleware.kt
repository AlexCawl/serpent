package org.alexcawl.serpent.redux.core

import org.alexcawl.serpent.redux.core.definition.DispatchChain
import org.alexcawl.serpent.redux.core.definition.Dispatcher
import org.alexcawl.serpent.redux.core.definition.Middleware
import org.alexcawl.serpent.redux.core.definition.MiddlewareDispatch
import org.alexcawl.serpent.redux.core.definition.Store
import org.alexcawl.serpent.redux.core.definition.StoreCreator
import org.alexcawl.serpent.redux.core.definition.StoreEnhancer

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
    return StoreEnhancer { storeCreator ->
        StoreCreator { reducer, initialState, en: StoreEnhancer<State>? ->
            val store = storeCreator.create(reducer, initialState, en)

            var dispatch = Dispatcher {
                error(
                    "Dispatching while constructing your middleware is not allowed. " +
                            "Other middleware would not be applied to this dispatch."
                )
            }
            val decoratedStore = object : Store<State> {
                override val coroutineContext = store.coroutineContext
                override val state = store.state
                override val dispatch: Dispatcher get() = dispatch
            }

            val originDispatch: Dispatcher = store.dispatch
            val chain: List<DispatchChain> =
                middlewares.map { middleware -> middleware.chainIn(decoratedStore) }

            dispatch = composeDispatchChain(chain).linkWith(originDispatch)

            decoratedStore
        }
    }
}
