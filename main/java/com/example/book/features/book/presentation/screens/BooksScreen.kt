package com.example.book.features.book.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.book.features.book.presentation.components.BookCard
import com.example.book.features.book.presentation.viewmodels.BooksViewModel
import com.example.book.features.book.presentation.viewmodels.BooksViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BooksScreen(
    factory: BooksViewModelFactory
) {
    val viewModel: BooksViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var query by remember { mutableStateOf("") }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Books", fontWeight = FontWeight.ExtraBold) }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(8.dp)
        ) {

            /** 🔍 BUSCADOR */
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Buscar libros...") },
                singleLine = true,
                enabled = !uiState.isLoading
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { viewModel.searchBooks(query) },
                modifier = Modifier.align(Alignment.End),
                enabled = query.isNotBlank() && !uiState.isLoading
            ) {
                Text("Buscar")
            }

            Spacer(modifier = Modifier.height(16.dp))

            /** 📦 CONTENIDO */
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                when {
                    uiState.isLoading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    uiState.error != null -> {
                        Text(
                            text = uiState.error ?: "Error desconocido",
                            color = Color.Red,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    uiState.books.isEmpty() -> {
                        Text(
                            text = "Escribe algo y presiona Buscar",
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    else -> {
                        LazyColumn(
                            contentPadding = PaddingValues(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(uiState.books) { book ->
                                BookCard(
                                    title = book.title ?: "Sin título",
                                    authors = book.authors ?: emptyList(),
                                    thumbnailUrl = book.thumbnailUrl
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
