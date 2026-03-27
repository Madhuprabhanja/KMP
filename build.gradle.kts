// build.gradle.kts file for Kotlin Multiplatform Student App

plugins {
    kotlin("multiplatform") version "1.5.31"
}

kotlin {
    jvm() // for Android
    ios() // for iOS

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.5.2")
                implementation("org.jetbrains.kotlinx:kotlinx-serialization-core:1.3.0")
                implementation("com.squareup.sqldelight:coroutines-extensions:1.5.0")
            }
        }
        val androidMain by getting {
            dependencies {
                implementation("io.ktor:ktor-client-android:1.6.5")
                implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.3.1")
            }
        }
        val iosMain by getting {
            dependencies {
                implementation("io.ktor:ktor-client-ios:1.6.5")
            }
        }
    }
}

repositories {
    google()
    mavenCentral()
}