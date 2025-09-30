package org.alexcawl.redux.logger

public interface ActionLogSerializer {
    public fun serialize(action: Any): String

    public data object Default : ActionLogSerializer {
        override fun serialize(action: Any): String {
            return "[$action]"
        }
    }
}
