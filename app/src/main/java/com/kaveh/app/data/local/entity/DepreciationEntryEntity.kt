package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "depreciation_entry",
    foreignKeys = [
        ForeignKey(
            entity = EquipmentAssetEntity::class,
            parentColumns = ["id"],
            childColumns = ["assetId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["assetId"], name = "idx_depreciation_asset")
    ]
)
data class DepreciationEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val assetId: Long,
    val amount: Long,
    val yearJalali: Int,
    val epochDay: Long
)
