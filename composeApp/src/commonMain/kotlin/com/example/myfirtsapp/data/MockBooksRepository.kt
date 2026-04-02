package com.example.myfirtsapp.data

import androidx.compose.ui.graphics.Color
import com.example.myfirtsapp.model.Book
import com.example.myfirtsapp.model.BookCoverPalette

interface BooksRepository {
    fun getBooks(): List<Book>
}

class MockBooksRepository : BooksRepository {
    override fun getBooks(): List<Book> = listOf(
        Book(
            id = "quiet-library",
            title = "The Quiet Library",
            author = "Alma Ortega",
            description = "A calm collection of essays about reading rituals, silence, and focused study.",
            palette = BookCoverPalette(
                start = Color(0xFF1B4D5E),
                end = Color(0xFF3A7CA5),
                accent = Color(0xFFEFD28D),
            ),
        ),
        Book(
            id = "atlas-tides",
            title = "Atlas of Tides",
            author = "Milo Rivera",
            description = "An illustrated journey through coastlines, trade routes, and stories hidden in the sea.",
            palette = BookCoverPalette(
                start = Color(0xFF1F5F5B),
                end = Color(0xFF57A773),
                accent = Color(0xFFFDF3C2),
            ),
        ),
        Book(
            id = "curious-minds",
            title = "Designing for Curious Minds",
            author = "Nadia Winters",
            description = "Practical product thinking for building learning experiences that stay clear and humane.",
            palette = BookCoverPalette(
                start = Color(0xFF5B2C6F),
                end = Color(0xFF9B59B6),
                accent = Color(0xFFFBE7C6),
            ),
        ),
        Book(
            id = "kotlin-horizon",
            title = "Kotlin Beyond the Horizon",
            author = "Samir Voss",
            description = "A pragmatic guide to multiplatform design, clean state flows, and resilient app architecture.",
            palette = BookCoverPalette(
                start = Color(0xFF7B341E),
                end = Color(0xFFDD6B20),
                accent = Color(0xFFFFE3B3),
            ),
        ),
        Book(
            id = "moonlit-city",
            title = "Maps for the Moonlit City",
            author = "Lucia Marin",
            description = "Short fiction that turns transit lines, alleyways, and rooftops into living memory.",
            palette = BookCoverPalette(
                start = Color(0xFF1E293B),
                end = Color(0xFF475569),
                accent = Color(0xFFCBD5F5),
            ),
        ),
        Book(
            id = "long-room",
            title = "The Long Room",
            author = "Elias Hart",
            description = "A character study set inside an archive where every document changes the next decision.",
            palette = BookCoverPalette(
                start = Color(0xFF6B4226),
                end = Color(0xFFA47148),
                accent = Color(0xFFF3E2C7),
            ),
        ),
    )
}
