package com.kaveh.app.domain.model

data class WorkOrderModel(
    val id: Long = 0,
    val orderNumber: String,
    val customerId: Long,
    val orderType: OrderType,
    val status: OrderStatus = OrderStatus.DRAFT,
    val notes: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
