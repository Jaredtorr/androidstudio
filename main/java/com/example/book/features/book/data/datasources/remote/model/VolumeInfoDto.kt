package com.example.book.features.book.data.datasources.remote.model

data class VolumeInfoDto(
    val title: String?,
    val authors: List<String>?,
    val publishedDate: String?,
    val description: String?,
    val imageLinks: ImageLinksDto?,
    val pageCount: Int?,
    val language: String?,
    val publisher: String?
)
