package org.alexcawl.redux.appState

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import org.alexcawl.redux.core.definition.Store

public inline fun <reified Slice1, R> Flow<AppState>.combineSlices1(
    crossinline transform: suspend (Slice1) -> R,
): Flow<R> = map { state -> transform(state.slice()) }

public inline fun <reified Slice1, reified Slice2, R> Store<AppState>.combineSlices2(
    noinline transform: suspend (Slice1, Slice2) -> R,
    sliceFlow1: Flow<Slice1> = state.slice<Slice1>(),
    sliceFlow2: Flow<Slice2> = state.slice<Slice2>(),
): Flow<R> {
    return combine(
        flow = sliceFlow1,
        flow2 = sliceFlow2,
        transform = transform,
    )
}

public inline fun <reified Slice1, reified Slice2, reified Slice3, R> Store<AppState>.combineSlices3(
    noinline transform: suspend (Slice1, Slice2, Slice3) -> R,
    sliceFlow1: Flow<Slice1> = state.slice<Slice1>(),
    sliceFlow2: Flow<Slice2> = state.slice<Slice2>(),
    sliceFlow3: Flow<Slice3> = state.slice<Slice3>(),
): Flow<R> {
    return combine(
        flow = sliceFlow1,
        flow2 = sliceFlow2,
        flow3 = sliceFlow3,
        transform = transform,
    )
}

public inline fun <reified Slice1, reified Slice2, reified Slice3, reified Slice4, R> Store<AppState>.combineSlices4(
    noinline transform: suspend (Slice1, Slice2, Slice3, Slice4) -> R,
    sliceFlow1: Flow<Slice1> = state.slice<Slice1>(),
    sliceFlow2: Flow<Slice2> = state.slice<Slice2>(),
    sliceFlow3: Flow<Slice3> = state.slice<Slice3>(),
    sliceFlow4: Flow<Slice4> = state.slice<Slice4>(),
): Flow<R> {
    return combine(
        flow = sliceFlow1,
        flow2 = sliceFlow2,
        flow3 = sliceFlow3,
        flow4 = sliceFlow4,
        transform = transform,
    )
}

public inline fun <reified Slice1, reified Slice2, reified Slice3, reified Slice4, reified Slice5, R> Store<AppState>.combineSlices5(
    noinline transform: suspend (Slice1, Slice2, Slice3, Slice4, Slice5) -> R,
    sliceFlow1: Flow<Slice1> = state.slice<Slice1>(),
    sliceFlow2: Flow<Slice2> = state.slice<Slice2>(),
    sliceFlow3: Flow<Slice3> = state.slice<Slice3>(),
    sliceFlow4: Flow<Slice4> = state.slice<Slice4>(),
    sliceFlow5: Flow<Slice5> = state.slice<Slice5>()
): Flow<R> {
    return combine(
        flow = sliceFlow1,
        flow2 = sliceFlow2,
        flow3 = sliceFlow3,
        flow4 = sliceFlow4,
        flow5 = sliceFlow5,
        transform = transform,
    )
}

public inline fun <reified Slice1, reified Slice2, reified Slice3, reified Slice4, reified Slice5, reified Slice6, R> Store<AppState>.combineSlices6(
    noinline transform: suspend (Slice1, Slice2, Slice3, Slice4, Slice5, Slice6) -> R,
    sliceFlow1: Flow<Slice1> = state.slice<Slice1>(),
    sliceFlow2: Flow<Slice2> = state.slice<Slice2>(),
    sliceFlow3: Flow<Slice3> = state.slice<Slice3>(),
    sliceFlow4: Flow<Slice4> = state.slice<Slice4>(),
    sliceFlow5: Flow<Slice5> = state.slice<Slice5>(),
    sliceFlow6: Flow<Slice6> = state.slice<Slice6>()
): Flow<R> {
    return combine(
        flow = sliceFlow1,
        flow2 = sliceFlow2,
        flow3 = sliceFlow3,
        flow4 = sliceFlow4,
        flow5 = sliceFlow5,
        flow6 = sliceFlow6,
        transform = transform,
    )
}

public inline fun <T1, T2, T3, T4, T5, T6, R> combine(
    flow: Flow<T1>,
    flow2: Flow<T2>,
    flow3: Flow<T3>,
    flow4: Flow<T4>,
    flow5: Flow<T5>,
    flow6: Flow<T6>,
    crossinline transform: suspend (T1, T2, T3, T4, T5, T6) -> R
): Flow<R> {
    return combine(flow, flow2, flow3, flow4, flow5, flow6) { args: Array<*> ->
        @Suppress("UNCHECKED_CAST")
        transform(
            args[0] as T1,
            args[1] as T2,
            args[2] as T3,
            args[3] as T4,
            args[4] as T5,
            args[5] as T6,
        )
    }
}
