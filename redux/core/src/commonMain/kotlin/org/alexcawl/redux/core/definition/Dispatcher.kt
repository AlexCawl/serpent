package org.alexcawl.redux.core.definition

/**
 * A functional interface representing a dispatcher responsible for sending actions to a Redux-like store.
 *
 * The [Dispatcher] is a core component in unidirectional data flow architectures, such as Redux,
 * where all state changes are triggered by dispatching actions. This interface defines a single method
 * that must be implemented: suspending invocation that accepts an action and returns a result.
 *
 * Implementations of this interface are expected to forward the given action to the store's
 * reducer(s) or middleware chain, potentially resulting in state mutation and side effects.
 * The return type is [Any] to allow flexibility (e.g., returning updated state, side effect result,
 * or confirmation signal), though typical usage may involve returning `Unit` or a specific result type.
 *
 * The use of `suspend` indicates that dispatching an action can be a coroutine-suspending operation,
 * allowing asynchronous processing such as handling middleware with async/await behavior (e.g., API calls).
 *
 * @see Store
 *
 */
public fun interface Dispatcher {
    /**
     * Suspends and processes the given action, triggering appropriate state changes.
     *
     * This operator allows instances of [Dispatcher] to be invoked like functions.
     *
     * @param action the action to dispatch; typically a data class representing an intent to change state
     * @return the result of processing the action
     */
    public suspend operator fun invoke(action: Any): Any
}
