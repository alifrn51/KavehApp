package com.kaveh.app.domain.calculator

import com.kaveh.app.core.util.AppResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class InventoryCalculatorTest {

    @Test
    fun `verifyConversionBalance succeeds when raw weight equals sum of outputs`() {
        val result = InventoryCalculator.verifyConversionBalance(
            rawWeightKg = 100.0,
            finishedWeightKg = 80.0,
            scrapWeightKg = 15.0,
            processLossWeightKg = 5.0
        )
        assertTrue(result is AppResult.Success)
    }

    @Test
    fun `verifyConversionBalance fails when outputs do not balance raw weight`() {
        val result = InventoryCalculator.verifyConversionBalance(
            rawWeightKg = 100.0,
            finishedWeightKg = 80.0,
            scrapWeightKg = 10.0,
            processLossWeightKg = 5.0
        )
        assertTrue(result is AppResult.Error)
    }

    @Test
    fun `validateStockDeduction succeeds when stock is sufficient`() {
        val result = InventoryCalculator.validateStockDeduction(
            stageName = "RAW_SHEET",
            currentStock = 50.0,
            requestedDeduction = 20.0
        )
        assertTrue(result is AppResult.Success)
        assertEquals(30.0, (result as AppResult.Success).data, 0.0001)
    }

    @Test
    fun `validateStockDeduction fails when stock is insufficient avoiding negative balance`() {
        val result = InventoryCalculator.validateStockDeduction(
            stageName = "RAW_SHEET",
            currentStock = 10.0,
            requestedDeduction = 20.0
        )
        assertTrue(result is AppResult.Error)
    }
}
