package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "delivery_voucher",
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
        Index(value = ["voucherNumber"], unique = true, name = "idx_voucher_number"),
        Index(value = ["workOrderId"], name = "idx_voucher_order"),
        Index(value = ["customerId"], name = "idx_voucher_customer")
    ]
)
data class DeliveryVoucherEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val voucherNumber: String,
    val workOrderId: Long,
    val customerId: Long,
    val driverName: String? = null,
    val plateNumber: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
