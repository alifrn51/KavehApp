package com.kaveh.app.domain.model

/**
 * DeliveryVoucher holds operational data ONLY. Zero pricing or monetary fields.
 */
data class DeliveryVoucherModel(
    val id: Long = 0,
    val voucherNumber: String,
    val workOrderId: Long,
    val customerId: Long,
    val driverName: String? = null,
    val plateNumber: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
