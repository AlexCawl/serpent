package org.alexcawl.serpent.shared.kmp

import platform.UIKit.UIDevice

public actual fun getPlatform(): Platform = IosPlatform()

private class IosPlatform : Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}
