package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "customer",
    indices = [
        Index(value = ["name"], name = "idx_customer_name"),
        Index(value = ["phoneNumber"], name = "idx_customer_phone")
    ]
)
data class CustomerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val phoneNumber: String? = null,
    val customerType: String = "REGULAR",
    val notes: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
