package com.kaveh.app.data.repository
import com.kaveh.app.data.local.dao.AttendanceDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.AttendanceRecordModel
import com.kaveh.app.domain.repository.AttendanceRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AttendanceRepositoryImpl @Inject constructor(
    private val attendanceDao: AttendanceDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : AttendanceRepository {
    override fun getAttendanceForDay(epochDay: Long): Flow<List<AttendanceRecordModel>> {
        return attendanceDao.getAttendanceForDay(epochDay).map { list -> list.map { it.toDomain() } }
    }

    override fun getAttendanceForEmployeePeriod(
        employeeId: Long,
        startEpochDay: Long,
        endEpochDay: Long
    ): Flow<List<AttendanceRecordModel>> {
        return attendanceDao.getAttendanceForEmployeePeriod(employeeId, startEpochDay, endEpochDay)
            .map { list -> list.map { it.toDomain() } }
    }

    override suspend fun recordAttendance(record: AttendanceRecordModel): Long = withContext(ioDispatcher) {
        attendanceDao.insertOrUpdateAttendance(record.toEntity())
    }
}