package com.homedepot.cart.network

import kotlinx.coroutines.delay
import java.io.IOException

class ResilienceInterceptor(
    private val maxRetries: Int = 3,
    private val initialDelayMs: Long = 500L
) {
    suspend fun <T> executeWithRetry(block: suspend () -> T): T {
        var currentAttempt = 0
        var currentDelay = initialDelayMs
        
        while (true) {
            try {
                return block()
            } catch (e: IOException) {
                currentAttempt++
                if (currentAttempt > maxRetries) {
                    throw e
                }
                delay(currentDelay)
                currentDelay *= 2 // Exponential backoff
            }
        }
    }
}
