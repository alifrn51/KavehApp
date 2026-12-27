package com.kaveh.app.domain.model

data class ExpenseModel(
    val id: Long = 0,
    val category: ExpenseCategory,
    val amount: Long,
    val paymentSource: PaymentDestination,
    val description: String,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
