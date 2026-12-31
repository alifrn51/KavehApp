package com.kaveh.app.data.repository
import com.kaveh.app.data.local.dao.BackupLogDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.BackupLogModel
import com.kaveh.app.domain.repository.BackupLogRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class BackupLogRepositoryImpl @Inject constructor(
    private val backupLogDao: BackupLogDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : BackupLogRepository {
    override fun getBackupLogs(): Flow<List<BackupLogModel>> {
        return backupLogDao.getBackupLogs().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun logBackup(log: BackupLogModel): Long = withContext(ioDispatcher) {
        backupLogDao.insertLog(log.toEntity())
    }
}
