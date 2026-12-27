package com.kaveh.app.domain.model

data class BackupLogModel(
    val id: Long = 0,
    val backupType: String,
    val filePath: String,
    val fileSizeBytes: Long,
    val status: String,
    val timestamp: Long = System.currentTimeMillis()
)
