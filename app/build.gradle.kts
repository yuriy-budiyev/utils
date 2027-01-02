plugins {
    alias(libs.plugins.android.application)
}

kotlin {
    jvmToolchain(25)
    compilerOptions.freeCompilerArgs.apply {
        add("-Xreturn-value-checker=full")
        add("-Xname-based-destructuring=complete")
        add("-Xcompanion-blocks-and-extensions")
        add("-Xwarning-level=NOTHING_TO_INLINE:disabled")
        add("-opt-in=kotlin.contracts.ExperimentalContracts")
        add("-opt-in=kotlinx.coroutines.ExperimentalCoroutinesApi")
    }
}

android {
    namespace = "com.github.yuriybudiyev.utils"

    buildToolsVersion = "37.0.0"

    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        applicationId = "com.github.yuriybudiyev.utils"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
            optimization {
                enable = true
                packageScope = setOf("**")
            }
        }
    }

    buildFeatures {
        buildConfig = true
    }

    dependenciesInfo {
        includeInApk = true
        includeInBundle = true
    }

    packaging {
        resources {
            excludes.add("/META-INF/**")
        }
    }
}

dependencies {
    implementation(libs.bundles.kotlin)
    implementation(libs.bundles.androidx.annotation)
    implementation(libs.bundles.androidx.core)
    implementation(libs.bundles.androidx.appcompat)
    implementation(libs.bundles.androidx.fragment)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.recyclerview)
    implementation(libs.google.material)
}
