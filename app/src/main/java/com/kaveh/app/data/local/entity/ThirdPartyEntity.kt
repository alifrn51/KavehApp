package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "third_party",
    indices = [Index(value = ["name"], name = "idx_third_party_name")]
)
data class ThirdPartyEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val category: String,
    val phoneNumber: String? = null,
    val notes: String? = null
)
