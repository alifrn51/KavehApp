package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "payment",
    foreignKeys = [
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = InvoiceEntity::class,
            parentColumns = ["id"],
            childColumns = ["invoiceId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["customerId"], name = "idx_payment_customer"),
        Index(value = ["invoiceId"], name = "idx_payment_invoice"),
        Index(value = ["paymentDestination"], name = "idx_payment_dest")
    ]
)
data class PaymentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerId: Long,
    val invoiceId: Long? = null,
    val amount: Long,
    val paymentDestination: String,
    val payeeEmployeeId: Long? = null,
    val payeeThirdPartyId: Long? = null,
    val paymentType: String = "DIRECT",
    val status: String = "COMPLETED",
    val trackingNumber: String? = null,
    val notes: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
