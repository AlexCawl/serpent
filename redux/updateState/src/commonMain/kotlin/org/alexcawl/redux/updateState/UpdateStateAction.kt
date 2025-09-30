package org.alexcawl.redux.updateState

public data class UpdateStateAction<State>(
    public val clarification: String,
    public val update: UpdateState<State>,
) {
    override fun toString(): String {
        return "UpdateStateAction($clarification)"
    }
}
