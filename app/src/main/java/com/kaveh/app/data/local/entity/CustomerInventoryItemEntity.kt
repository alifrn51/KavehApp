package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "customer_inventory_item",
    foreignKeys = [
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = MaterialSpecEntity::class,
            parentColumns = ["id"],
            childColumns = ["materialSpecId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["customerId", "materialSpecId", "stage"], name = "idx_cust_inv_cust_spec_stage"),
        Index(value = ["materialSpecId"], name = "idx_cust_inv_spec")
    ]
)
data class CustomerInventoryItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerId: Long,
    val materialSpecId: Long,
    val stage: String,
    val lengthMm: Double,
    val widthMm: Double,
    val quantity: Double,
    val totalWeightKg: Double,
    val updatedAt: Long = System.currentTimeMillis()
)
