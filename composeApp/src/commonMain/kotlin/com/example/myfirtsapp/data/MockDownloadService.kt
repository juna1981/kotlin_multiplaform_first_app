package com.example.myfirtsapp.data

import com.example.myfirtsapp.model.Book
import com.example.myfirtsapp.model.DownloadType
import com.example.myfirtsapp.model.SessionUser

interface DownloadService {
    fun requestDownload(
        user: SessionUser,
        book: Book,
        type: DownloadType,
    ): Result<Unit>
}

class MockDownloadService : DownloadService {
    override fun requestDownload(
        user: SessionUser,
        book: Book,
        type: DownloadType,
    ): Result<Unit> = Result.success(Unit)
}
