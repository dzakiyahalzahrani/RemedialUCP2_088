package com.example.remeducp2.data.entity

import androidx.room.Entity

@Entity(
    tableName = "book_category_cross_ref",
    primaryKeys = ["bookId", "categoryId"]
)
data class BookCategoryCrossRef(
    val bookId: Int,
    val categoryId: Int
)