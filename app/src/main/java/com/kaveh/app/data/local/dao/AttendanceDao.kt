package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface AttendanceDao {
    @Query("SELECT * FROM attendance_record WHERE epochDay = :epochDay")
    fun getAttendanceForDay(epochDay: Long): Flow<List<AttendanceRecordEntity>>

    @Query("SELECT * FROM attendance_record WHERE employeeId = :employeeId AND epochDay BETWEEN :startDay AND :endDay")
    fun getAttendanceForEmployeePeriod(employeeId: Long, startDay: Long, endDay: Long): Flow<List<AttendanceRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateAttendance(record: AttendanceRecordEntity): Long
}