package com.homedepot.cart.network

import kotlinx.coroutines.runBlocking
import java.io.IOException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ChaosResilienceTest {

    private val resilienceInterceptor = ResilienceInterceptor(maxRetries = 2, initialDelayMs = 10L)

    @Test
    fun testResilienceRecoversFromTransientNetworkFailures() = runBlocking {
        var attempts = 0
        
        // Simulate a flaky network that fails twice with IOException, then succeeds on the 3rd attempt
        val result = resilienceInterceptor.executeWithRetry {
            attempts++
            if (attempts < 3) {
                throw IOException("Simulated network drop / timeout in retail warehouse")
            }
            "SuccessAfterChaos"
        }

        assertEquals("SuccessAfterChaos", result)
        assertEquals(3, attempts)
    }

    @Test
    fun testResilienceExhaustsRetriesAndThrows() = runBlocking {
        var attempts = 0

        // Simulate a total service blackout where all retry attempts fail
        assertFailsWith<IOException> {
            resilienceInterceptor.executeWithRetry {
                attempts++
                throw IOException("Persistent backend blackout")
            }
        }
        
        assertEquals(3, attempts) // Initial attempt + 2 retries
    }
}
