package org.alexcawl.serpent.convention.common.system

public enum class Architecture(public val code: String) {
    X_64(code = "x64"),
    ARM_64(code = "arm64");

    public companion object {
        public val currentArchitecture: Architecture
            get() {
                return when (val osArch = System.getProperty("os.arch")) {
                    "x86_64", "amd64" -> X_64
                    "aarch64" -> ARM_64
                    else -> error("Unsupported arch: $osArch")
                }
            }
    }
}
