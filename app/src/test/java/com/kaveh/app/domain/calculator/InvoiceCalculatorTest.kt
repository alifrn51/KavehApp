package com.kaveh.app.domain.calculator

import com.kaveh.app.core.util.AppResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class InvoiceCalculatorTest {

    @Test
    fun `calculateLineWage calculates correct wage using Long amount`() {
        val result = InvoiceCalculator.calculateLineWage(quantity = 10, manualWagePerUnit = 250_000L)
        assertTrue(result is AppResult.Success)
        assertEquals(2_500_000L, (result as AppResult.Success).data)
    }

    @Test
    fun `calculateInvoiceTotals correctly applies tax and remaining balance`() {
        val result = InvoiceCalculator.calculateInvoiceTotals(
            linesWageSum = 1_000_000L,
            materialAmount = 500_000L,
            discountAmount = 100_000L,
            taxRatePercent = 10.0,
            alreadyPaidAmount = 500_000L
        )
        assertTrue(result is AppResult.Success)
        val totals = (result as AppResult.Success).data
        assertEquals(1_400_000L, totals.finalAmount - totals.taxAmount) // Taxable base = (1.5M - 100k) = 1.4M
        assertEquals(140_000L, totals.taxAmount) // 10% of 1.4M
        assertEquals(1_540_000L, totals.finalAmount)
        assertEquals(1_040_000L, totals.remainingBalance) // 1.54M - 500k
    }
}
