package com.example.myfirtsapp.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.myfirtsapp.data.AppStatisticsStore
import com.example.myfirtsapp.data.AuthRepository
import com.example.myfirtsapp.data.BooksRepository
import com.example.myfirtsapp.data.DownloadService
import com.example.myfirtsapp.data.MockAuthRepository
import com.example.myfirtsapp.data.MockBooksRepository
import com.example.myfirtsapp.data.MockDownloadService
import com.example.myfirtsapp.model.AppLanguage
import com.example.myfirtsapp.model.AppMessage
import com.example.myfirtsapp.model.AppSection
import com.example.myfirtsapp.model.Book
import com.example.myfirtsapp.model.BookshelfViewMode
import com.example.myfirtsapp.model.DownloadType
import com.example.myfirtsapp.model.SessionUser
import com.example.myfirtsapp.model.StatisticsSnapshot

@Composable
fun rememberBookshelfAppState(): BookshelfAppState = remember {
    BookshelfAppState(
        authRepository = MockAuthRepository(),
        booksRepository = MockBooksRepository(),
        downloadService = MockDownloadService(),
        statisticsStore = AppStatisticsStore(),
    )
}

@Stable
class BookshelfAppState(
    private val authRepository: AuthRepository,
    booksRepository: BooksRepository,
    private val downloadService: DownloadService,
    private val statisticsStore: AppStatisticsStore,
) {
    val books: List<Book> = booksRepository.getBooks()

    var currentUser by mutableStateOf<SessionUser?>(null)
        private set

    var currentLanguage by mutableStateOf(AppLanguage.ENGLISH)
        private set

    var currentSection by mutableStateOf(AppSection.BOOKSHELF)
        private set

    var bookshelfViewMode by mutableStateOf(BookshelfViewMode.GRID)
        private set

    val statistics: StatisticsSnapshot
        get() = statisticsStore.snapshot(
            books = books,
            currentLanguage = currentLanguage,
            currentUser = currentUser,
        )

    fun login(identifier: String, password: String): AppMessage {
        val result = authRepository.login(identifier = identifier, password = password)
        return result.fold(
            onSuccess = { user ->
                currentUser = user
                currentSection = AppSection.BOOKSHELF
                statisticsStore.recordLogin()
                AppMessage.LoginSucceeded(user.identifier)
            },
            onFailure = { throwable ->
                val reason = throwable.message ?: "Unable to log in."
                statisticsStore.recordError(reason)
                AppMessage.LoginFailed(reason)
            },
        )
    }

    fun logout(): AppMessage? {
        val previousUser = currentUser ?: return null
        currentUser = null
        currentSection = AppSection.BOOKSHELF
        return AppMessage.LogoutSucceeded(previousUser.identifier)
    }

    fun selectLanguage(language: AppLanguage) {
        currentLanguage = language
    }

    fun selectSection(section: AppSection) {
        currentSection = section
    }

    fun setViewMode(viewMode: BookshelfViewMode) {
        bookshelfViewMode = viewMode
    }

    fun requestDownload(book: Book, type: DownloadType): AppMessage {
        val user = currentUser
            ?: return AppMessage.DownloadFailed(
                bookTitle = book.title,
                type = type,
                reason = "No active session.",
            ).also { statisticsStore.recordError("No active session.") }

        val result = downloadService.requestDownload(
            user = user,
            book = book,
            type = type,
        )
        return result.fold(
            onSuccess = {
                statisticsStore.recordDownload(book, type)
                AppMessage.DownloadSucceeded(book.title, type)
            },
            onFailure = { throwable ->
                val reason = throwable.message ?: "Mock download failed."
                statisticsStore.recordError(reason)
                AppMessage.DownloadFailed(book.title, type, reason)
            },
        )
    }
}
