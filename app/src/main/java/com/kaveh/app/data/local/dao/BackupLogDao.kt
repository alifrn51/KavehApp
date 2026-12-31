package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface BackupLogDao {
    @Query("SELECT * FROM backup_log ORDER BY timestamp DESC")
    fun getBackupLogs(): Flow<List<BackupLogEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertLog(log: BackupLogEntity): Long
}
