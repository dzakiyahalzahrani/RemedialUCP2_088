package com.example.remeducp2.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "audit_logs")
data class AuditLogEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val tableName: String,
    val beforeData: String,
    val afterData: String,
    val action: String,
    val timestamp: Long = System.currentTimeMillis()
)