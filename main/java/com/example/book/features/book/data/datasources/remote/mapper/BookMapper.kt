package com.example.book.features.book.data.datasources.remote.mapper

import com.example.book.features.book.data.datasources.remote.model.BookDto
import com.example.book.features.book.domain.entities.Book


fun BookDto.toDomain(): Book {
    return Book(
        id = id,
        title = volumeInfo?.title,
        authors = volumeInfo?.authors,
        publishedDate = volumeInfo?.publishedDate,
        description = volumeInfo?.description,
        thumbnailUrl = volumeInfo?.imageLinks?.thumbnail,
        pageCount = volumeInfo?.pageCount,
        language = volumeInfo?.language,
        publisher = volumeInfo?.publisher
    )
}