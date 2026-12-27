package com.kaveh.app.domain.model

data class ConversionMappingModel(
    val id: Long = 0,
    val workOrderId: Long,
    val rawSheetInventoryId: Long,
    val finishedGoodQuantity: Int,
    val scrapQuantity: Int,
    val scrapLengthMm: Double,
    val scrapWidthMm: Double,
    val processLossWeightKg: Double
)
