package com.example.remeducp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remeducp2.data.entity.BookEntity
import com.example.remeducp2.data.repository.BookRepository
import kotlinx.coroutines.launch

class CategoryViewModel(
    private val repository: BookRepository
) : ViewModel() {

    fun addCategory(name: String) {
        val book = BookEntity(
            name = name,
            isDeleted = false
        )
        viewModelScope.launch {
            repository.insert(book)
        }
    }

    fun deleteCategory(id: Int) {
        viewModelScope.launch {
            repository.softDelete(id)
        }
    }
}