package org.alexcawl.redux.useCase

internal expect fun <T> atomicBlock(lock: Any, block: () -> T): T
