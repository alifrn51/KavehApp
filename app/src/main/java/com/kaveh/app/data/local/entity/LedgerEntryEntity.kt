package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "ledger_entry",
    foreignKeys = [
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["customerId"], name = "idx_ledger_customer"),
        Index(value = ["employeeId"], name = "idx_ledger_employee"),
        Index(value = ["epochDay"], name = "idx_ledger_epoch")
    ]
)
data class LedgerEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerId: Long? = null,
    val employeeId: Long? = null,
    val thirdPartyId: Long? = null,
    val entryType: String,
    val amount: Long,
    val description: String,
    val referenceType: String,
    val referenceId: Long,
    val isReversal: Boolean = false,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
