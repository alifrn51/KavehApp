package com.kaveh.app.domain.model

data class InvoiceModel(
    val id: Long = 0,
    val invoiceNumber: String,
    val workOrderId: Long,
    val customerId: Long,
    val totalWageAmount: Long, // Monetary -> Long
    val totalMaterialAmount: Long, // Monetary -> Long
    val discountAmount: Long, // Monetary -> Long
    val taxAmount: Long, // Monetary -> Long
    val finalAmount: Long, // Monetary -> Long
    val paidAmount: Long, // Monetary -> Long
    val remainingBalance: Long, // Monetary -> Long
    val status: InvoiceStatus = InvoiceStatus.ISSUED,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
