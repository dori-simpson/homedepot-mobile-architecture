package com.homedepot.cart.core

import io.opentelemetry.api.GlobalOpenTelemetry
import io.opentelemetry.api.trace.Tracer

class CartRecoveryEngine(
    private val tracer: Tracer = GlobalOpenTelemetry.getTracer("cart-recovery-engine")
) {
    // Calculates recovery probability and drives conversion optimization
    fun evaluateCartForRecovery(itemCount: Int, subtotal: Double): ConversionAction {
        val span = tracer.spanBuilder("evaluate_cart_conversion").startSpan()
        try {
            return when {
                itemCount == 0 -> {
                    span.setAttribute("cart.status", "empty")
                    ConversionAction.PromptEmptyState
                }
                subtotal > 100.0 -> {
                    span.setAttribute("cart.status", "high_value")
                    // Drive results by offering free shipping or financing incentives for high-value carts
                    ConversionAction.ApplyHighValueIncentive(discountEligible = true)
                }
                else -> {
                    span.setAttribute("cart.status", "standard")
                    ConversionAction.ProceedToCheckout
                }
            }
        } finally {
            span.end()
        }
    }
}

sealed class ConversionAction {
    object PromptEmptyState : ConversionAction()
    data class ApplyHighValueIncentive(val discountEligible: Boolean) : ConversionAction()
    object ProceedToCheckout : ConversionAction()
}
