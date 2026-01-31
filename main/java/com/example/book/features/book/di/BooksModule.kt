package com.example.book.features.book.di

import com.example.book.core.di.AppContainer
import com.example.book.features.book.domain.usecase.GetBooksUseCase
import com.example.book.features.book.presentation.viewmodels.BooksViewModelFactory

class BooksModule(
    private val appContainer: AppContainer
) {

    private fun provideGetBooksUseCase(): GetBooksUseCase {
        return GetBooksUseCase(appContainer.booksRepository)
    }

    fun provideBooksViewModelFactory(): BooksViewModelFactory {
        return BooksViewModelFactory(
            getBooksUseCase = provideGetBooksUseCase()
        )
    }
}