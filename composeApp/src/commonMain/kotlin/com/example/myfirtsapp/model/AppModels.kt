package com.example.myfirtsapp.model

import androidx.compose.ui.graphics.Color

enum class AppLanguage {
    ENGLISH,
    SPANISH,
}

enum class AppSection {
    BOOKSHELF,
    STATISTICS,
}

enum class BookshelfViewMode {
    GRID,
    LIST,
}

enum class DownloadType {
    LIGHTWEIGHT,
    FULL,
}

data class SessionUser(
    val identifier: String,
)

data class BookCoverPalette(
    val start: Color,
    val end: Color,
    val accent: Color,
)

data class Book(
    val id: String,
    val title: String,
    val author: String,
    val description: String,
    val palette: BookCoverPalette,
)

data class BookDownloadStat(
    val bookId: String,
    val title: String,
    val count: Int,
)

data class StatisticsSnapshot(
    val totalDownloads: Int,
    val lightweightDownloads: Int,
    val fullDownloads: Int,
    val bookDownloads: List<BookDownloadStat>,
    val lastDownloadedBookTitle: String?,
    val simulatedErrors: Int,
    val lastErrorMessage: String?,
    val loginCount: Int,
    val currentLanguage: AppLanguage,
    val activeUser: String?,
)

sealed interface AppMessage {
    data class LoginSucceeded(val identifier: String) : AppMessage

    data class LoginFailed(val reason: String) : AppMessage

    data class LogoutSucceeded(val identifier: String) : AppMessage

    data class DownloadSucceeded(val bookTitle: String, val type: DownloadType) : AppMessage

    data class DownloadFailed(
        val bookTitle: String,
        val type: DownloadType,
        val reason: String,
    ) : AppMessage
}
