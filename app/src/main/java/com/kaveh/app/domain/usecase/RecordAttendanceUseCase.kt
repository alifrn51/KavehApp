package com.kaveh.app.domain.usecase

import com.kaveh.app.domain.model.AttendanceRecordModel
import com.kaveh.app.domain.repository.AttendanceRepository
import javax.inject.Inject

class RecordAttendanceUseCase @Inject constructor(
    private val attendanceRepository: AttendanceRepository
) {
    suspend operator fun invoke(record: AttendanceRecordModel): Long {
        return attendanceRepository.recordAttendance(record)
    }
}
