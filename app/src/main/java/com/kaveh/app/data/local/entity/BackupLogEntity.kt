package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "backup_log")
data class BackupLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val backupType: String,
    val filePath: String,
    val fileSizeBytes: Long,
    val status: String,
    val timestamp: Long = System.currentTimeMillis()
)
