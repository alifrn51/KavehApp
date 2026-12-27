package com.kaveh.app.domain.model

data class InventoryLedgerEntryModel(
    val id: Long = 0,
    val customerId: Long,
    val materialSpecId: Long,
    val stage: InventoryStage,
    val quantityChange: Double,
    val weightChangeKg: Double,
    val referenceType: String,
    val referenceId: Long,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
