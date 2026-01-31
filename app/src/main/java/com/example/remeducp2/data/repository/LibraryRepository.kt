package com.example.remeducp2.data.repository

import com.example.remeducp2.data.dao.AuditLogDao
import com.example.remeducp2.data.dao.CategoryDao
import com.example.remeducp2.data.entity.AuditLogEntity
import com.example.remeducp2.data.entity.CategoryEntity

class LibraryRepository(
    private val categoryDao: CategoryDao,
    private val auditLogDao: AuditLogDao
) {

    suspend fun insertCategory(name: String) {
        categoryDao.insert(
            CategoryEntity(name = name)
        )
    }

    suspend fun deleteCategory(categoryId: Int) {
        try {
            categoryDao.deleteCategorySafe(categoryId)

            auditLogDao.insert(
                AuditLogEntity(
                    tableName = "categories",
                    beforeData = "categoryId=$categoryId",
                    afterData = "isDeleted=true",
                    action = "DELETE"
                )
            )
        } catch (e: Exception) {

            throw e
        }
    }
}