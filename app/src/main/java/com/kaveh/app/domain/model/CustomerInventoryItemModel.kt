package com.kaveh.app.domain.model

data class CustomerInventoryItemModel(
    val id: Long = 0,
    val customerId: Long,
    val materialSpecId: Long,
    val stage: InventoryStage,
    val lengthMm: Double,
    val widthMm: Double,
    val quantity: Double,
    val totalWeightKg: Double,
    val updatedAt: Long = System.currentTimeMillis()
)
