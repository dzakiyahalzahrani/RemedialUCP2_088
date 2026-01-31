package com.example.remeducp2.data.dao

import androidx.room.*
import com.example.remeducp2.data.entity.CategoryEntity

@Dao
interface CategoryDao {

    @Insert
    suspend fun insert(category: CategoryEntity)

    @Query("SELECT * FROM categories WHERE categoryId = :id")
    suspend fun getById(id: Int): CategoryEntity?

    @Query("UPDATE categories SET isDeleted = 1 WHERE categoryId = :id")
    suspend fun softDelete(id: Int)


    @Transaction
    suspend fun deleteCategorySafe(categoryId: Int) {
        val category = getById(categoryId) ?: return


        val hasBorrowedBook = false

        if (hasBorrowedBook) {
            throw Exception("Masih ada buku dipinjam")
        }

        softDelete(categoryId)
    }
}