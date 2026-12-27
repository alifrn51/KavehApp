package com.kaveh.app.domain.model

data class CustomerModel(
    val id: Long = 0,
    val name: String,
    val phoneNumber: String? = null,
    val customerType: CustomerType = CustomerType.REGULAR,
    val notes: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
