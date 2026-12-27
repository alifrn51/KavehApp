package com.kaveh.app.domain.model

data class AttendanceRecordModel(
    val id: Long = 0,
    val employeeId: Long,
    val epochDay: Long,
    val status: AttendanceStatus = AttendanceStatus.PRESENT,
    val isManualOverride: Boolean = false,
    val notes: String? = null
)
