package com.homedepot.cart.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CartRecoveryEngineTest {

    private val engine = CartRecoveryEngine()

    @Test
    fun testHighValueCartTriggersIncentive() {
        val action = engine.evaluateCartForRecovery(itemCount = 3, subtotal = 150.0)
        assertTrue(action is ConversionAction.ApplyHighValueIncentive)
        assertEquals(true, (action as ConversionAction.ApplyHighValueIncentive).discountEligible)
    }

    @Test
    fun testStandardCartProceedsToCheckout() {
        val action = engine.evaluateCartForRecovery(itemCount = 1, subtotal = 49.99)
        assertTrue(action is ConversionAction.ProceedToCheckout)
    }

    @Test
    fun testEmptyCartPromptsState() {
        val action = engine.evaluateCartForRecovery(itemCount = 0, subtotal = 0.0)
        assertTrue(action is ConversionAction.PromptEmptyState)
    }
}
