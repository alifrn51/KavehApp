package com.kaveh.app.domain.repository

import com.kaveh.app.domain.model.AttendanceRecordModel
import kotlinx.coroutines.flow.Flow

interface AttendanceRepository {
    fun getAttendanceForDay(epochDay: Long): Flow<List<AttendanceRecordModel>>
    fun getAttendanceForEmployeePeriod(employeeId: Long, startEpochDay: Long, endEpochDay: Long): Flow<List<AttendanceRecordModel>>
    suspend fun recordAttendance(record: AttendanceRecordModel): Long
}
