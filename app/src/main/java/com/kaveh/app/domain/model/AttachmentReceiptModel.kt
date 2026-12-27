package com.kaveh.app.domain.model

data class AttachmentReceiptModel(
    val id: Long = 0,
    val paymentId: Long,
    val filePath: String,
    val fileType: String,
    val createdAt: Long = System.currentTimeMillis()
)
