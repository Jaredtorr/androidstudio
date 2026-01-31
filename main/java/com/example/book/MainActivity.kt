package com.example.book

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.book.core.di.AppContainer
import com.example.book.core.ui.theme.BookTheme
import com.example.book.features.book.di.BooksModule
import com.example.book.features.book.presentation.screens.BooksScreen

class MainActivity : ComponentActivity() {

    lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        appContainer = AppContainer(this)
        val booksModule = BooksModule(appContainer)

        enableEdgeToEdge()

        setContent {
            BookTheme {
                BooksScreen(
                    factory = booksModule.provideBooksViewModelFactory()
                )
            }
        }
    }
}
