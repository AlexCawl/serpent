package org.alexcawl.redux.core.definition


/**
 * A function interface that allows enhancing or extending the functionality of a store creation process
 * in a Redux-like architecture.
 *
 * Store enhancers are typically used to add middleware, enable developer tools, or otherwise wrap
 * or modify the behavior of the store created by a [StoreCreator]. Instead of directly creating a store,
 * a [StoreEnhancer] takes a store creator function and returns a new, enhanced store creator with
 * additional capabilities.
 *
 * This pattern supports composability — multiple enhancers can be applied sequentially, each wrapping
 * or modifying the store creation logic in a layered fashion.
 *
 * @param State The type of the state managed by the store.
 *
 * @see StoreCreator
 */
public fun interface StoreEnhancer<State> {
    /**
     * Transforms the given [storeCreator] into a potentially enhanced or wrapped version
     * of the store creator.
     *
     * @param storeCreator A function that creates a [Store] instance from an initial state.
     *
     *
     * @return A new [StoreCreator] that may include additional behavior before, after,
     *         or around the original store creation logic.
     */
    public fun enhance(storeCreator: StoreCreator<State>): StoreCreator<State>
}
