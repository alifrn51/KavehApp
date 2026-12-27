package com.kaveh.app.domain.model

data class WorkOrderLineModel(
    val id: Long = 0,
    val workOrderId: Long,
    val operationType: String, // خم‌کاری, برش‌کاری, پانچ
    val materialSpecId: Long,
    val lengthMm: Double,
    val widthMm: Double,
    val quantity: Int,
    val unitNameSnapshot: String,
    val manualWageSnapshot: Long, // Monetary -> Long
    val lineTotalWage: Long // Monetary -> Long
)
