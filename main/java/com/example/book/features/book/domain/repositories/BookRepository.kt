package com.example.book.features.book.domain.repositories

import com.example.book.features.book.domain.entities.Book

interface BooksRepository {
    suspend fun getBooks(query: String): List<Book>
}