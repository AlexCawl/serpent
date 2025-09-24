package org.alexcawl.gradle.convention.common.convention

import org.gradle.api.Project

public interface Convention {
    public fun Project.install()
}
