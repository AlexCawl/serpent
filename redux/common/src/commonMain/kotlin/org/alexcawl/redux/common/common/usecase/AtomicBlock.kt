package org.alexcawl.redux.common.common.usecase

internal expect fun <T> atomicBlock(
    lock: Any,
    block: () -> T
): T
