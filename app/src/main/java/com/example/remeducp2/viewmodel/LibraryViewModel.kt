package com.example.remeducp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remeducp2.data.entity.BookEntity
import com.example.remeducp2.data.repository.BookRepository
import kotlinx.coroutines.launch

class LibraryViewModel(
    private val repository: BookRepository
) : ViewModel() {

    fun addCategory(name: String) {
        if (name.isBlank()) return

        val category = BookEntity(
            title = name,      // 🔥 INI YANG BENAR
            isDeleted = false
        )

        viewModelScope.launch {
            repository.insert(category)
        }
    }

    fun deleteCategory(id: Int) {
        viewModelScope.launch {
            repository.softDelete(id)
        }
    }
}
