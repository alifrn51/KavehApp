package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "equipment_asset")
data class EquipmentAssetEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val purchasePrice: Long,
    val usefulLifeYears: Int,
    val purchaseEpochDay: Long
)
