package com.example.book.features.book.domain.entities

data class Book(
    val id: String?,
    val title: String?,
    val authors: List<String>?,
    val publishedDate: String?,
    val description: String?,
    val thumbnailUrl: String?,
    val pageCount: Int?,
    val language: String?,
    val publisher: String?
)

