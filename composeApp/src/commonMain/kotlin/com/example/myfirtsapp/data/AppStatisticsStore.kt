package com.example.myfirtsapp.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.myfirtsapp.model.AppLanguage
import com.example.myfirtsapp.model.Book
import com.example.myfirtsapp.model.BookDownloadStat
import com.example.myfirtsapp.model.DownloadType
import com.example.myfirtsapp.model.SessionUser
import com.example.myfirtsapp.model.StatisticsSnapshot

class AppStatisticsStore {
    private var loginCount by mutableIntStateOf(0)
    private var lightweightDownloads by mutableIntStateOf(0)
    private var fullDownloads by mutableIntStateOf(0)
    private var simulatedErrors by mutableIntStateOf(0)
    private var lastDownloadedBookTitle by mutableStateOf<String?>(null)
    private var lastErrorMessage by mutableStateOf<String?>(null)
    private val downloadsByBook = mutableStateMapOf<String, Int>()

    fun recordLogin() {
        loginCount += 1
    }

    fun recordDownload(book: Book, type: DownloadType) {
        when (type) {
            DownloadType.LIGHTWEIGHT -> lightweightDownloads += 1
            DownloadType.FULL -> fullDownloads += 1
        }
        lastDownloadedBookTitle = book.title
        downloadsByBook[book.id] = (downloadsByBook[book.id] ?: 0) + 1
    }

    fun recordError(message: String) {
        simulatedErrors += 1
        lastErrorMessage = message
    }

    fun snapshot(
        books: List<Book>,
        currentLanguage: AppLanguage,
        currentUser: SessionUser?,
    ): StatisticsSnapshot {
        val bookDownloads = books
            .map { book ->
                BookDownloadStat(
                    bookId = book.id,
                    title = book.title,
                    count = downloadsByBook[book.id] ?: 0,
                )
            }
            .sortedWith(
                compareByDescending<BookDownloadStat> { it.count }
                    .thenBy { it.title },
            )

        return StatisticsSnapshot(
            totalDownloads = lightweightDownloads + fullDownloads,
            lightweightDownloads = lightweightDownloads,
            fullDownloads = fullDownloads,
            bookDownloads = bookDownloads,
            lastDownloadedBookTitle = lastDownloadedBookTitle,
            simulatedErrors = simulatedErrors,
            lastErrorMessage = lastErrorMessage,
            loginCount = loginCount,
            currentLanguage = currentLanguage,
            activeUser = currentUser?.identifier,
        )
    }
}
