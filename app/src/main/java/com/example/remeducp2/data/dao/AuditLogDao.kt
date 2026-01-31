package com.example.remeducp2.data.dao

import androidx.room.Dao
import androidx.room.Insert
import com.example.remeducp2.data.entity.AuditLogEntity

@Dao
interface AuditLogDao {
    @Insert
    suspend fun insert(log: AuditLogEntity)
}