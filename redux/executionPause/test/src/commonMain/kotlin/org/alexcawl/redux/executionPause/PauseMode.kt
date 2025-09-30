package org.alexcawl.redux.executionPause

internal sealed interface PauseMode {

    data object SkipAll: PauseMode

    data object PauseOnEveryMark: PauseMode

    data class PauseOnMark(val matcher: (label: String?) -> Boolean): PauseMode
}
