package org.alexcawl.redux.core.definition


/**
 * A functional interface that defines a factory for creating [Store] instances.
 *
 * Implementations of this interface are responsible for constructing and returning a [Store] object
 * based on the provided [Reducer], initial [State], and an optional [StoreEnhancer]. This pattern enables
 * advanced store configuration, such as applying middleware, developer tools, or other extensions
 * at the time of creation.
 *
 * @param State The type of the state managed by the store. Typically an immutable data class
 *              representing the full or partial application state.
 *
 * @see Reducer
 * @see Store
 * @see StoreEnhancer
 */
public fun interface StoreCreator<State> {
    /**
     * Creates a new [Store] instance with the given reducer, initial state, and optional enhancer.
     *
     * This method initializes the store by combining the state transition logic (reducer),
     * the starting state value, and an enhancer that may extend the store’s capabilities.
     * If the enhancer is `null`, the store is created with basic functionality — only dispatching
     * actions and notifying subscribers.
     *
     * The returned store is ready to process actions via [Store.dispatch].
     *
     * @param reducer A [Reducer] function that defines how the state changes in response to dispatched actions.
     *                It must be pure and should not have side effects.
     *
     * @param initialState The initial state of the store. Serves as the starting point of the state evolution.
     *                     Should not be null; use a meaningful default if no data is available.
     *
     * @param enhancer An optional [StoreEnhancer] that can wrap or modify the store creation process.
     *                 Commonly used to inject middleware (e.g., logging, async actions), time-travel debugging,
     *                 or other runtime features. Pass `null` for no enhancement.
     *
     * @return A fully initialized [Store] instance capable of handling actions, updating state via the reducer,
     *         and notifying subscribers of state changes.
     */
    public fun create(
        reducer: Reducer<State>,
        initialState: State,
        enhancer: StoreEnhancer<State>?,
    ): Store<State>
}
