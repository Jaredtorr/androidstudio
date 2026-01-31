package com.example.book.features.book.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.book.features.book.domain.usecase.GetBooksUseCase
import com.example.book.features.book.presentation.screens.BooksUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BooksViewModel(
    private val getBooksUseCase: GetBooksUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BooksUiState())
    val uiState = _uiState.asStateFlow()

    /** Se llama SOLO cuando el usuario presiona Buscar */
    fun searchBooks(query: String) {
        if (query.isBlank()) {
            _uiState.update {
                it.copy(
                    books = emptyList(),
                    error = "Ingresa un texto para buscar"
                )
            }
            return
        }

        _uiState.update {
            it.copy(
                isLoading = true,
                books = emptyList(),
                error = null
            )
        }

        viewModelScope.launch {
            val result = getBooksUseCase(query)

            _uiState.update {
                result.fold(
                    onSuccess = { books ->
                        it.copy(
                            isLoading = false,
                            books = books,
                            error = null
                        )
                    },
                    onFailure = { error ->
                        it.copy(
                            isLoading = false,
                            books = emptyList(),
                            error = error.message ?: "Error al buscar libros"
                        )
                    }
                )
            }
        }
    }
}
