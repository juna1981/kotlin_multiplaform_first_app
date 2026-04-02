package com.example.myfirtsapp.features.bookshelf.domain.repository

import com.example.myfirtsapp.features.bookshelf.domain.model.Book
import com.example.myfirtsapp.features.bookshelf.domain.model.DownloadType
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    fun getBooksStream(): Flow<List<Book>>
    suspend fun incrementDownloadCount(bookId: String, type: DownloadType)
}
