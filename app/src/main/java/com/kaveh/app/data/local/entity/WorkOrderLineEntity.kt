package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "work_order_line",
    foreignKeys = [
        ForeignKey(
            entity = WorkOrderEntity::class,
            parentColumns = ["id"],
            childColumns = ["workOrderId"],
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
        Index(value = ["workOrderId"], name = "idx_order_line_order_id"),
        Index(value = ["materialSpecId"], name = "idx_order_line_spec_id")
    ]
)
data class WorkOrderLineEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val workOrderId: Long,
    val operationType: String,
    val materialSpecId: Long,
    val lengthMm: Double,
    val widthMm: Double,
    val quantity: Int,
    val unitNameSnapshot: String,
    val manualWageSnapshot: Long,
    val lineTotalWage: Long
)
