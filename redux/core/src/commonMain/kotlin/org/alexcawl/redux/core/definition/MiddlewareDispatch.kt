package org.alexcawl.redux.core.definition

/**
 * A functional interface representing a middleware dispatch function in a Redux-like architecture.
 *
 * Middleware provides an extensibility point in the Redux flow, allowing interception of actions
 * before they reach the reducer. This enables powerful capabilities such as logging, crash reporting,
 * asynchronous API calls, routing, and more.
 *
 * This interface is a suspending function interface (SAM), meaning it can be implemented using a lambda.
 * It integrates with Kotlin's coroutines, allowing non-blocking operations within middleware.
 *
 * @param State The type of the state managed by the store, ensuring type safety throughout the system.
 *
 * @see Store
 * @see Dispatcher
 */
public fun interface MiddlewareDispatch<State> {
    /**
     * The core function that executes the middleware logic.
     *
     * This method is invoked whenever an action is dispatched through the store, and it receives
     * the current execution context: the store, the next dispatcher in the chain, and the action.
     *
     * Implementations should typically perform any pre-processing (e.g. logging, validation),
     * optionally transform or cancel the action, possibly dispatch additional actions,
     * and then delegate to [next] to continue processing the action.
     *
     * The return value is propagated back through the middleware chain and may be used by upstream
     * middleware or the original dispatcher.
     *
     * @param store A reference to the current [Store] instance.
     *
     * @param next The next [Dispatcher] in the middleware chain. Calling `next(action)` passes
     *             control to the next middleware or the reducer if this is the final middleware.
     *             Skipping this call effectively stops the action from being processed further.
     *
     * @param action The action being dispatched. Represented as [Any] since actions are typically
     *               plain data objects (e.g., sealed class instances, data classes) that carry
     *               information about what occurred. The middleware may inspect the action type
     *               and react accordingly.
     *
     * @return A value of type [Any], which may represent:
     *   - The result of [next] (common case)
     *   - A custom response (e.g., for thunk-like behavior)
     *   - A coroutine job or deferred result
     *   - An error or exception (if rethrown)
     */
    public suspend operator fun invoke(store: Store<State>, next: Dispatcher, action: Any): Any
}
