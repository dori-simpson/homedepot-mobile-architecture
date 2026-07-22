# Mobile Cart Architecture & Engineering Standards

## Overview
This repository houses the modular, high-resilience cart execution engine designed for large-scale retail environments. It addresses critical scaling bottlenecks: offline network drops, backend contract evolution, and strict observability requirements.

## Architectural Pillars

### 1. Modular Separation of Concerns (`cart-core`, `cart-network`, `cart-ui`)
- **`cart-core`**: Houses domain entities, business logic, and shared state models independent of UI frameworks.
- **`cart-network`**: Manages API contracts via **Apollo Kotlin**, schema generation, and offline-first SQLite normalized caching.
- **`cart-ui`**: Decoupled presentation layer utilizing modern components.

### 2. Destructive Testing & Contract Verification
- Utilizes containerized **WireMock** via Docker Compose to validate client behavior under failure modes (timeouts, HTTP 503 errors, and payload mismatches).
- Automated test suites validate caching persistence and state restoration during sudden application lifecycle kills.

### 3. Observability & RUM Tracing
- Integrated with **OpenTelemetry** (`otel-collector`) to track end-to-end request latencies, client-side mutations, and error rates in real-time, feeding structured logs for rapid production triage.
