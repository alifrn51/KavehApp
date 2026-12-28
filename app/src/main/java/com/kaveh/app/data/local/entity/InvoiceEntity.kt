package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "invoice",
    foreignKeys = [
        ForeignKey(
            entity = WorkOrderEntity::class,
            parentColumns = ["id"],
            childColumns = ["workOrderId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["invoiceNumber"], unique = true, name = "idx_invoice_number"),
        Index(value = ["customerId"], name = "idx_invoice_customer"),
        Index(value = ["workOrderId"], name = "idx_invoice_work_order")
    ]
)
data class InvoiceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val invoiceNumber: String,
    val workOrderId: Long,
    val customerId: Long,
    val totalWageAmount: Long,
    val totalMaterialAmount: Long,
    val discountAmount: Long,
    val taxAmount: Long,
    val finalAmount: Long,
    val paidAmount: Long,
    val remainingBalance: Long,
    val status: String = "ISSUED",
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
