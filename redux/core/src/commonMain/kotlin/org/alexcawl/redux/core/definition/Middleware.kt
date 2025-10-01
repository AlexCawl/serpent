package org.alexcawl.redux.core.definition

/**
 * Represents a functional interface for defining middleware in a Redux-like architecture.
 *
 * Middleware provides a way to extend the functionality of the store by intercepting actions
 * before they reach the reducer, enabling side effects, logging, asynchronous operations,
 * or other custom behaviors. This interface is used to plug custom processing logic into
 * the dispatch pipeline.
 *
 * Implementations of this interface should define how the [DispatchChain] is constructed
 * when the middleware is applied to a [Store]. The [chainIn] function is invoked once when
 * the middleware is registered, receiving the current store instance, and must return a
 * [DispatchChain] that will be used to process dispatched actions.
 *
 * @param State The type representing the state managed by the store. Middleware can inspect
 *              the current state and pass actions along the chain.
 *
 * @see Store
 * @see DispatchChain
 * @see Dispatcher
 */
public fun interface Middleware<State> {
    /**
     * Called once when the middleware is applied to a store, allowing the middleware
     * to hook into the dispatch chain.
     *
     * @param store The store instance to which this middleware is being applied.
     *              Can be used to access current state or dispatch additional actions.
     *
     * @return A [DispatchChain] that defines how actions are processed before and after
     *         being passed to the next middleware or reducer.
     */
    public fun chainIn(store: Store<State>): DispatchChain
}
