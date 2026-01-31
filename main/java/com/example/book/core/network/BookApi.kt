package com.example.book.core.network

import com.example.book.features.book.data.datasources.remote.model.BooksResponse
import retrofit2.http.GET
import retrofit2.http.Query


interface BookApi {

    @GET("volumes")
    suspend fun getBooks(
        @Query("q") query: String,
        @Query("maxResults") maxResults: Int = 10,
        @Query("key") apiKey: String
    ): BooksResponse
}