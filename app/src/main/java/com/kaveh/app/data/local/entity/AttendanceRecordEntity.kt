package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "attendance_record",
    foreignKeys = [
        ForeignKey(
            entity = EmployeeEntity::class,
            parentColumns = ["id"],
            childColumns = ["employeeId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["employeeId", "epochDay"], unique = true, name = "idx_attendance_emp_day"),
        Index(value = ["employeeId"], name = "idx_attendance_employee")
    ]
)
data class AttendanceRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val employeeId: Long,
    val epochDay: Long,
    val status: String = "PRESENT",
    val isManualOverride: Boolean = false,
    val notes: String? = null
)
