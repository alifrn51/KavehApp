package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "inventory_ledger_entry",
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
        Index(value = ["customerId"], name = "idx_inv_ledger_cust"),
        Index(value = ["materialSpecId"], name = "idx_inv_ledger_spec"),
        Index(value = ["referenceType", "referenceId"], name = "idx_inv_ledger_ref")
    ]
)
data class InventoryLedgerEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerId: Long,
    val materialSpecId: Long,
    val stage: String,
    val quantityChange: Double,
    val weightChangeKg: Double,
    val referenceType: String,
    val referenceId: Long,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
