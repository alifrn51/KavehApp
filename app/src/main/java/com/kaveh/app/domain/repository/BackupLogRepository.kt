package com.kaveh.app.domain.repository

import com.kaveh.app.domain.model.BackupLogModel
import kotlinx.coroutines.flow.Flow

interface BackupLogRepository {
    fun getBackupLogs(): Flow<List<BackupLogModel>>
    suspend fun logBackup(log: BackupLogModel): Long
}
