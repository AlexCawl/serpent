package org.alexcawl.redux.appState

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.alexcawl.redux.core.definition.Store
import kotlin.reflect.KClass

public fun <Slice: Any> AppState.slice(sliceType: KClass<Slice>): Slice {
    val sliceId: String = getSliceIdFor(sliceType = sliceType)
    val slice: Any = requireNotNull(value = slices[sliceId]) {
        "There is no state slice of type: ${sliceType.simpleName}"
        "slices = ${slices.keys}"
        "SliceId = $sliceId"
    }
    require(value = sliceType.isInstance(value = slice)) {
        "State slice must be of type: ${sliceType.simpleName}." +
            "Check maybe you registered states with same class names ('simpleNames')."
    }
    @Suppress("UNCHECKED_CAST")
    return slice as Slice
}

public inline fun <reified Slice: Any> AppState.slice(): Slice {
    return slice(sliceType = Slice::class)
}

public inline fun <reified Slice> Store<AppState>.slice(): Slice {
    return state.value.slice()
}

public inline fun <reified Slice> Flow<AppState>.slice(): Flow<Slice> {
    return map { state: AppState -> state.slice() }
}
