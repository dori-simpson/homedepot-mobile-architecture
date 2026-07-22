plugins {
    kotlin("jvm") version "1.9.22"
}

dependencies {
    implementation(project(":cart-core"))
    implementation(project(":cart-network"))

    // Coroutines for UI state handling
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.0")

    // Unit Testing
    testImplementation("org.jetbrains.kotlin:kotlin-test")
}
