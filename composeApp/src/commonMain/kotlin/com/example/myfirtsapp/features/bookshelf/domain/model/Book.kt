package com.example.myfirtsapp.features.bookshelf.domain.model

data class Book(
    val id: String,
    val title: String,
    val description: String,
    val coverUrl: String,
    val lightFileUrl: String,
    val fullFileUrl: String,
    val downloadCount: Int = 0,
    val fileSizeLightMb: Double,
    val fileSizeFullMb: Double,
)
