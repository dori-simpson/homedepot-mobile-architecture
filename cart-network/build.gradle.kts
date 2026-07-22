plugins {
    kotlin("jvm") version "1.9.22"
    id("com.apollographql.apollo3") version "3.8.2"
}

dependencies {
    // Apollo GraphQL Client & SQLite Caching
    implementation("com.apollographql.apollo3:apollo-runtime:3.8.2")
    implementation("com.apollographql.apollo3:apollo-normalized-cache-sqlite:3.8.2")

    // Async & Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.0")

    // OpenTelemetry Mobile Tracing SDK
    implementation("io.opentelemetry:opentelemetry-api:1.35.0")
    implementation("io.opentelemetry:opentelemetry-sdk:1.35.0")

    // Unit Testing
    testImplementation("org.jetbrains.kotlin:kotlin-test")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.0")
}

apollo {
    service("service") {
        packageName.set("com.homedepot.cart.network")
    }
}
