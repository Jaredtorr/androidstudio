package com.example.book.features.book.data.datasources.remote.model

data class BooksResponse(
    val items: List<BookDto>
)

data class BookDto(
    val id: String,
    val title: String,
    val authors: List<String>,
    val thumbnailUrl: String?,
    val volumeInfo: VolumeInfoDto?
)