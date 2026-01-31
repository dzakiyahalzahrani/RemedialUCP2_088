package com.example.remeducp2.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.remeducp2.data.entity.BookEntity

@Dao
interface BookDao {

    @Insert
    suspend fun insert(book: BookEntity)

    @Query("SELECT * FROM books WHERE bookId = :id AND isDeleted = 0")
    suspend fun getById(id: Int): BookEntity?

    @Query("UPDATE books SET isDeleted = 1 WHERE bookId = :id")
    suspend fun softDelete(id: Int)
}