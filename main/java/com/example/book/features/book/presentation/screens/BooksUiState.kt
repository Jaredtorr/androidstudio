package com.example.book.features.book.presentation.screens

import com.example.book.features.book.domain.entities.Book

data class BooksUiState(
    val isLoading: Boolean = false,
    val books: List<Book> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)
