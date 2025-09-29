package org.alexcawl.redux.common.common.slice

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import org.alexcawl.redux.core.definition.Store
import kotlin.reflect.KClass

public fun <Slice: Any> AppState.slice(sliceType: KClass<Slice>): Slice {
    val sliceId = getSliceIdFor(sliceType)

    val slice = requireNotNull(slices[sliceId]) {
        "There is no state slice of type: ${sliceType.simpleName}"
        "slices = ${slices.keys}"
        "SliceId = $sliceId"
    }
    require(sliceType.isInstance(slice)) {
        "State slice must be of type: ${sliceType.simpleName}." +
            "Check maybe you registered states with same class names ('simpleNames')."
    }
    @Suppress("UNCHECKED_CAST")
    return slice as Slice
}

public inline fun <reified Slice: Any> AppState.slice(): Slice = slice(Slice::class)

public inline fun <reified Slice> Flow<AppState>.mapSlice(): Flow<Slice> = map { state: AppState -> state.slice() }

public inline fun <reified Slice> Store<AppState>.currentSlice(): Slice = state.value.slice()

public inline fun <reified Slice, R> Flow<AppState>.transformSlice(
    crossinline transform: suspend (Slice) -> R,
): Flow<R> = map { state -> transform(state.slice()) }

public inline fun <reified Slice1, reified Slice2, R> Store<AppState>.combineSlices2(
    noinline transform: suspend (Slice1, Slice2) -> R,
    sliceFlow1: Flow<Slice1> = state.mapSlice(),
    sliceFlow2: Flow<Slice2> = state.mapSlice(),
): Flow<R> {
    return combine(sliceFlow1, sliceFlow2, transform)
}

public inline fun <reified Slice1, reified Slice2, reified Slice3, R> Store<AppState>.combineSlices3(
    noinline transform: suspend (Slice1, Slice2, Slice3) -> R,
    sliceFlow1: Flow<Slice1> = state.mapSlice(),
    sliceFlow2: Flow<Slice2> = state.mapSlice(),
    sliceFlow3: Flow<Slice3> = state.mapSlice(),
): Flow<R> {
    return combine(sliceFlow1, sliceFlow2, sliceFlow3, transform)
}

public inline fun <reified Slice1, reified Slice2, reified Slice3, reified Slice4, R> Store<AppState>.combineSlices4(
    noinline transform: suspend (Slice1, Slice2, Slice3, Slice4) -> R,
    sliceFlow1: Flow<Slice1> = state.mapSlice(),
    sliceFlow2: Flow<Slice2> = state.mapSlice(),
    sliceFlow3: Flow<Slice3> = state.mapSlice(),
    sliceFlow4: Flow<Slice4> = state.mapSlice(),
): Flow<R> {
    return combine(sliceFlow1, sliceFlow2, sliceFlow3, sliceFlow4, transform)
}

public inline fun <reified Slice1, reified Slice2, reified Slice3, reified Slice4, reified Slice5, R> Store<AppState>.combineSlices5(
    noinline transform: suspend (Slice1, Slice2, Slice3, Slice4, Slice5) -> R,
    sliceFlow1: Flow<Slice1> = state.mapSlice(),
    sliceFlow2: Flow<Slice2> = state.mapSlice(),
    sliceFlow3: Flow<Slice3> = state.mapSlice(),
    sliceFlow4: Flow<Slice4> = state.mapSlice(),
    sliceFlow5: Flow<Slice5> = state.mapSlice()
): Flow<R> {
    return combine(sliceFlow1, sliceFlow2, sliceFlow3, sliceFlow4, sliceFlow5, transform)
}

public inline fun <reified Slice1, reified Slice2, reified Slice3, reified Slice4, reified Slice5, reified Slice6, R> Store<AppState>.combineSlices6(
    noinline transform: suspend (Slice1, Slice2, Slice3, Slice4, Slice5, Slice6) -> R,
    sliceFlow1: Flow<Slice1> = state.mapSlice(),
    sliceFlow2: Flow<Slice2> = state.mapSlice(),
    sliceFlow3: Flow<Slice3> = state.mapSlice(),
    sliceFlow4: Flow<Slice4> = state.mapSlice(),
    sliceFlow5: Flow<Slice5> = state.mapSlice(),
    sliceFlow6: Flow<Slice6> = state.mapSlice()
): Flow<R> {
    return combine(
        sliceFlow1,
        sliceFlow2,
        sliceFlow3,
        sliceFlow4,
        sliceFlow5,
        sliceFlow6,
        transform
    )
}

public fun KClass<*>.asSliceId(): String = requireNotNull(getStrIdentifier) {
    "State class must have non null 'qualifiedName'. May be your state class is local or anonymous."
}

/**
 * Resolve state slice id by its type. You must register your slice to key mappings in [AppState.sliceClassToId]
 * on first state init.
 */
public fun AppState.getSliceIdFor(sliceType: KClass<*>): String {
    return sliceClassToId[sliceType] ?: sliceType.asSliceId()
}

/**
 * [KClass.qualifiedName] in jvm, and [KClass.simpleName] in web (because in js we don't have 'qualifiedName' reflection api).
 */
internal expect val KClass<*>.getStrIdentifier: String?
