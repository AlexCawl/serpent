@file:OptIn(ExperimentalWasmDsl::class)

package org.alexcawl.gradle.convention.plugin.configuration.target

import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpackConfig.DevServer

internal class WasmJsTargetConvention(
    override val moduleType: ModuleType,
) : TargetConvention {

    override fun Project.install() {
        kotlinMultiplatformConfiguration {
            wasmJs {
                browser {
                    if (moduleType == ModuleType.APPLICATION) {
                        commonWebpackConfig {
                            outputFileName = OUTPUT_FILE_NAME
                            devServer = (devServer ?: DevServer()).apply {
                                port = DEV_SERVER_PORT
                                static = (static ?: mutableListOf()).apply {
                                    // Serve sources to debug inside browser
                                    add(project.rootDir.path)
                                    add(project.projectDir.path)
                                }
                            }
                        }
                        testTask {
                            useKarma {
                                useChromeHeadless()
                                useChromium()
                            }
                        }
                        binaries.executable()
                    }
                }
            }
        }
    }

    private companion object {
        private const val OUTPUT_FILE_NAME = "composeApp.js"
        private const val DEV_SERVER_PORT = 8082
    }
}
