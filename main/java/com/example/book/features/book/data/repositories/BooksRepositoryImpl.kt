package com.example.book.features.book.data.repositories

import com.example.book.BuildConfig
import com.example.book.features.book.domain.repositories.BooksRepository
import com.example.book.features.book.data.datasources.remote.mapper.toDomain
import com.example.book.features.book.domain.entities.Book
import com.example.book.core.network.BookApi

class BooksRepositoryImpl(
    private val api: BookApi
) : BooksRepository {

    override suspend fun getBooks(query: String): List<Book> {
        val response = api.getBooks(
            query = query,
            apiKey = BuildConfig.BOOKS_API_KEY
        )
        return response.items.map { it.toDomain() }
    }
}
