package org.alexcawl.redux.core.definition

/**
 * A functional interface representing a chainable dispatch mechanism in a Redux-like architecture.
 *
 * Implementations of this interface are responsible for creating a pipeline of [Dispatcher] functions,
 * where each link in the chain can process an action before passing it to the next dispatcher.
 * This enables middleware-like behavior, where side effects, logging, routing, or other intercepting
 * logic can be applied before or after the action reaches the store's reducer.
 *
 * The [linkWith] function takes a [Dispatcher] (typically the next dispatcher in the chain,
 * such as the store’s actual dispatch function) and returns a new [Dispatcher] that represents
 * the combined behavior of the current link and the provided next dispatcher.
 *
 * @see Dispatcher for the function type used to dispatch actions.
 *
 */
public fun interface DispatchChain {
    /**
     * Links this dispatch chain element with the next [Dispatcher] in the pipeline.
     *
     * @param next The subsequent dispatcher to which the action will be forwarded.
     *             This is typically the actual store dispatcher or the next middleware.
     * @return A new [Dispatcher] that encapsulates the logic of this chain link and
     *         delegates to [next] appropriately, enabling a chained execution flow.
     */
    public fun linkWith(next: Dispatcher): Dispatcher
}
