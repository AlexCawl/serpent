package org.alexcawl.serpent.convention.common.system

public enum class OperatingSystem(public val code: String) {
    MAC_OS(code = "macos"),
    WINDOWS(code = "windows"),
    LINUX(code = "linux");

    public companion object {
        public val currentOperatingSystem: OperatingSystem
            get() {
                val osName: String = System.getProperty("os.name")
                return when {
                    osName == "Mac OS X" -> MAC_OS
                    osName.startsWith("Win") -> WINDOWS
                    osName.startsWith("Linux") -> LINUX
                    else -> error("Unsupported OS: $osName")
                }
            }
    }
}
