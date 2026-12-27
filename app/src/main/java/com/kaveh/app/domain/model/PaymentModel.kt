package com.kaveh.app.domain.model

data class PaymentModel(
    val id: Long = 0,
    val customerId: Long,
    val invoiceId: Long? = null,
    val amount: Long,
    val destination: PaymentDestination,
    val payeeEmployeeId: Long? = null,
    val payeeThirdPartyId: Long? = null,
    val paymentType: PaymentType = PaymentType.DIRECT,
    val status: PaymentStatus = PaymentStatus.COMPLETED,
    val trackingNumber: String? = null,
    val notes: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
