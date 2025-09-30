package org.alexcawl.redux.appState

import kotlin.reflect.KClass

@ConsistentCopyVisibility
public data class AppState private constructor(
    public val slices: Map<String, Any> = emptyMap(),
    public val slicesIds: Map<KClass<*>, String> = emptyMap(),
) {
    public fun copy(slices: Map<String, Any> = this.slices): AppState {
        return copy(slices = slices, slicesIds = this.slicesIds)
    }

    public companion object {
        public fun create(
            slices: Map<String, Any> = emptyMap(),
            slicesIds: Map<KClass<*>, String>? = null,
        ): AppState {
            return AppState(
                slices = slices,
                slicesIds = slicesIds ?: slices
                    .map { (_, value) -> value::class to value::class.asSliceId() }
                    .toMap(),
            )
        }
    }
}
