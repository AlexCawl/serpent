package org.alexcawl.redux.useCase

internal actual fun <T> atomicBlock(lock: Any, block: () -> T): T {
    // in web we don't need synchronized block
    return block()
}
