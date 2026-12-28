package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "conversion_mapping",
    foreignKeys = [
        ForeignKey(
            entity = WorkOrderEntity::class,
            parentColumns = ["id"],
            childColumns = ["workOrderId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = CustomerInventoryItemEntity::class,
            parentColumns = ["id"],
            childColumns = ["rawSheetInventoryId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["workOrderId"], name = "idx_conv_work_order"),
        Index(value = ["rawSheetInventoryId"], name = "idx_conv_raw_inventory")
    ]
)
data class ConversionMappingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val workOrderId: Long,
    val rawSheetInventoryId: Long,
    val finishedGoodQuantity: Int,
    val scrapQuantity: Int,
    val scrapLengthMm: Double,
    val scrapWidthMm: Double,
    val processLossWeightKg: Double
)
