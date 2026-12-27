package com.kaveh.app.domain.model

data class LedgerEntryModel(
    val id: Long = 0,
    val customerId: Long? = null,
    val employeeId: Long? = null,
    val thirdPartyId: Long? = null,
    val entryType: LedgerType,
    val amount: Long,
    val description: String,
    val referenceType: String,
    val referenceId: Long,
    val isReversal: Boolean = false,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
