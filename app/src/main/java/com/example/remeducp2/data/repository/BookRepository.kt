package com.example.remeducp2.data.repository

import com.example.remeducp2.data.dao.BookDao
import com.example.remeducp2.data.entity.BookEntity

class BookRepository(
    private val bookDao: BookDao
) {

    suspend fun insert(book: BookEntity) {
        bookDao.insert(book)
    }

    suspend fun softDelete(id: Int) {
        bookDao.softDelete(id)
    }
}