plugins {
    alias(cameraLibs.plugins.kotlinMultiplatform)
    alias(cameraLibs.plugins.androidKotlinMultiplatformLibrary)
    alias(cameraLibs.plugins.androidLint)
    alias(cameraLibs.plugins.composeMultiplatform)
    alias(cameraLibs.plugins.composeCompiler)
}

kotlin {
    androidLibrary {
        namespace = "com.wiswm.camera"
        compileSdk = 36
        minSdk = 24

        withHostTestBuilder {
        }

        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    val xcfName = "cameraKit"

    iosX64 {
        binaries.framework {
            baseName = xcfName
        }
    }

    iosArm64 {
        binaries.framework {
            baseName = xcfName
        }
    }

    iosSimulatorArm64 {
        binaries.framework {
            baseName = xcfName
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(compose.foundation)
                implementation(compose.material3)
                implementation(compose.components.resources)
            }
        }

        commonTest {
            dependencies {
                implementation(cameraLibs.kotlin.test)
            }
        }

        androidMain {
            dependencies {
                implementation(cameraLibs.androidx.activity.compose)
                implementation(cameraLibs.bundles.cameraX)
                implementation(cameraLibs.accompanist.permissions)
            }
        }

        getByName("androidDeviceTest") {
            dependencies {
                implementation(cameraLibs.androidx.runner)
                implementation(cameraLibs.androidx.core)
                implementation(cameraLibs.androidx.testExt.junit)
            }
        }

        iosMain {
            dependencies {
            }
        }
    }
}