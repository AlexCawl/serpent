package org.alexcawl.redux.common.common.slice

import kotlin.reflect.KClass

public class AppState(
    public val slices: Map<String, Any> = emptyMap(),
) {
    internal var sliceClassToId: Map<KClass<*>, String> = emptyMap()

    public fun copy(
        slices: Map<String, Any> = this.slices,
    ): AppState {
        return AppState(
            slices = slices,
        ).apply new@{ this@new.sliceClassToId = this@AppState.sliceClassToId }
    }

    public fun copy(
        slices: Map<String, Any> = this.slices,
        sliceClassToId: Map<KClass<*>, String> = this.sliceClassToId,
    ): AppState {
        return AppState(
            slices = slices,
        ).apply new@{ this@new.sliceClassToId = sliceClassToId }
    }

    public override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false

        other as AppState

        return slices == other.slices
    }

    public override fun hashCode(): Int {
        return slices.hashCode()
    }

    public override fun toString(): String {
        return "AppState(slices=$slices)"
    }

    @Deprecated("For backward compatibility")
    public fun component1(): Map<String, Any> = slices
}

public fun createAppState(
    slices: Map<String, Any> = emptyMap(),
    sliceClassToId: Map<KClass<*>, String> = emptyMap(),
): AppState {
    return AppState(slices = slices).apply {
        this.sliceClassToId = sliceClassToId
    }
}

@Deprecated("Use regular copy instead")
public fun copyAppState(
    origin: AppState,
    sliceClassToId: Map<KClass<*>, String> = emptyMap(),
): AppState {
    return origin.copy().apply { this.sliceClassToId = sliceClassToId }
}
