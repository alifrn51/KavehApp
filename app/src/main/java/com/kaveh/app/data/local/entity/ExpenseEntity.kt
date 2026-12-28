package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expense")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val category: String,
    val amount: Long,
    val paymentSource: String,
    val description: String,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)
