package com.example.book.features.book.domain.usecase

import com.example.book.features.book.domain.entities.Book
import com.example.book.features.book.domain.repositories.BooksRepository

class GetBooksUseCase(
    private val repository: BooksRepository
) {

    suspend operator fun invoke(query: String): Result<List<Book>> {
        return try {
            val books = repository.getBooks(query)

            val normalizedBooks = books.map { book ->
                book.copy(
                    title = book.title ?: "Sin título",
                    authors = book.authors ?: emptyList()
                )
            }

            if (normalizedBooks.isEmpty()) {
                Result.failure(Exception("No se encontraron libros"))
            } else {
                Result.success(normalizedBooks)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
