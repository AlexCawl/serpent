package org.alexcawl.redux.useCase

internal actual fun <T> atomicBlock(lock: Any, block: () -> T): T {
    return synchronized(lock = lock, block = block)
}
