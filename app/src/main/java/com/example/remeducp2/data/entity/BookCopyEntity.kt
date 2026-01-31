package com.example.remeducp2.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "book_copies")
data class BookCopyEntity(
    @PrimaryKey(autoGenerate = true)
    val copyId: Int = 0,
    val bookId: Int,
    val status: BookStatus,
    val isDeleted: Boolean = false
)

enum class BookStatus {
    AVAILABLE,
    BORROWED
}