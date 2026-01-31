package com.example.book.core.di

import android.content.Context
import com.example.book.BuildConfig
import com.example.book.core.network.BookApi
import com.example.book.features.book.data.repositories.BooksRepositoryImpl
import com.example.book.features.book.domain.repositories.BooksRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val booksApi: BookApi by lazy {
        retrofit.create(BookApi::class.java)
    }

    val booksRepository: BooksRepository by lazy {
        BooksRepositoryImpl(booksApi)
    }
}