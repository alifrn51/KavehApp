package com.kaveh.app.domain.calculator

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.PaymentDestination
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OffsetPaymentCalculatorTest {

    @Test
    fun `3-way offset payment reduces customer debt and payee liability without inflating cash or bank`() {
        val result = OffsetPaymentCalculator.calculatePaymentImpact(
            amount = 5_000_000L,
            destination = PaymentDestination.EMPLOYEE
        )
        assertTrue(result is AppResult.Success)
        val impact = (result as AppResult.Success).data
        assertEquals(-5_000_000L, impact.customerDebtChange)
        assertEquals(-5_000_000L, impact.payeeLiabilityChange)
        assertEquals(0L, impact.workshopCashChange)
        assertEquals(0L, impact.workshopBankChange)
    }

    @Test
    fun `direct cash payment increases workshop cash and reduces customer debt`() {
        val result = OffsetPaymentCalculator.calculatePaymentImpact(
            amount = 3_000_000L,
            destination = PaymentDestination.WORKSHOP_CASH
        )
        assertTrue(result is AppResult.Success)
        val impact = (result as AppResult.Success).data
        assertEquals(-3_000_000L, impact.customerDebtChange)
        assertEquals(0L, impact.payeeLiabilityChange)
        assertEquals(3_000_000L, impact.workshopCashChange)
        assertEquals(0L, impact.workshopBankChange)
    }
}
