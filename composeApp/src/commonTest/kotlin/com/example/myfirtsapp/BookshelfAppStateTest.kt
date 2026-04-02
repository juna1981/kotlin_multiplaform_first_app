package com.example.myfirtsapp

import com.example.myfirtsapp.app.BookshelfAppState
import com.example.myfirtsapp.data.AppStatisticsStore
import com.example.myfirtsapp.data.MockAuthRepository
import com.example.myfirtsapp.data.MockBooksRepository
import com.example.myfirtsapp.data.MockDownloadService
import com.example.myfirtsapp.model.AppMessage
import com.example.myfirtsapp.model.DownloadType
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

class BookshelfAppStateTest {

    @Test
    fun loginStoresUserAndIncrementsLoginMetric() {
        val appState = createAppState()

        val message = appState.login(
            identifier = "reader@example.com",
            password = "secret",
        )

        assertIs<AppMessage.LoginSucceeded>(message)
        assertEquals("reader@example.com", appState.currentUser?.identifier)
        assertEquals(1, appState.statistics.loginCount)
        assertEquals("reader@example.com", appState.statistics.activeUser)
    }

    @Test
    fun downloadUpdatesStatisticsFromUserActions() {
        val appState = createAppState()
        appState.login(identifier = "reader@example.com", password = "secret")

        val selectedBook = appState.books.first()
        val message = appState.requestDownload(
            book = selectedBook,
            type = DownloadType.FULL,
        )

        assertIs<AppMessage.DownloadSucceeded>(message)
        assertEquals(1, appState.statistics.totalDownloads)
        assertEquals(1, appState.statistics.fullDownloads)
        assertEquals(selectedBook.title, appState.statistics.lastDownloadedBookTitle)
        assertEquals(
            1,
            appState.statistics.bookDownloads.first { it.bookId == selectedBook.id }.count,
        )
    }

    @Test
    fun logoutClearsTheSessionButKeepsHistory() {
        val appState = createAppState()
        appState.login(identifier = "reader@example.com", password = "secret")

        val message = appState.logout()

        assertIs<AppMessage.LogoutSucceeded>(message)
        assertNull(appState.currentUser)
        assertNull(appState.statistics.activeUser)
        assertEquals(1, appState.statistics.loginCount)
    }

    private fun createAppState(): BookshelfAppState = BookshelfAppState(
        authRepository = MockAuthRepository(),
        booksRepository = MockBooksRepository(),
        downloadService = MockDownloadService(),
        statisticsStore = AppStatisticsStore(),
    )
}
