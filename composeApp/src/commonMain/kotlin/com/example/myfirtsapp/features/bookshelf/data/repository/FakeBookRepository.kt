package com.example.myfirtsapp.features.bookshelf.data.repository

import com.example.myfirtsapp.features.bookshelf.domain.model.Book
import com.example.myfirtsapp.features.bookshelf.domain.model.DownloadType
import com.example.myfirtsapp.features.bookshelf.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** Repositorio en memoria con 8 libros de ejemplo. */
class FakeBookRepository : BookRepository {

    private val _books = MutableStateFlow(sampleBooks)

    override fun getBooksStream(): Flow<List<Book>> = _books.asStateFlow()

    override suspend fun incrementDownloadCount(bookId: String, type: DownloadType) {
        _books.update { list ->
            list.map { book ->
                if (book.id == bookId) book.copy(downloadCount = book.downloadCount + 1)
                else book
            }
        }
    }

    companion object {
        val sampleBooks = listOf(
            Book(
                id = "1",
                title = "El Señor de los Anillos",
                description = "La épica historia de Frodo Bolsón y su travesía para destruir el Único Anillo en el Monte del Destino, acompañado por la Comunidad del Anillo.",
                coverUrl = "https://picsum.photos/seed/book1/300/450",
                lightFileUrl = "https://example.com/lotr-light.pdf",
                fullFileUrl = "https://example.com/lotr-full.pdf",
                fileSizeLightMb = 2.3,
                fileSizeFullMb = 18.7,
            ),
            Book(
                id = "2",
                title = "Clean Code",
                description = "Robert C. Martin explica cómo escribir código limpio, mantenible y legible. Una lectura esencial para todo desarrollador de software profesional.",
                coverUrl = "https://picsum.photos/seed/book2/300/450",
                lightFileUrl = "https://example.com/cleancode-light.pdf",
                fullFileUrl = "https://example.com/cleancode-full.pdf",
                fileSizeLightMb = 1.8,
                fileSizeFullMb = 12.4,
            ),
            Book(
                id = "3",
                title = "Dune",
                description = "En el árido planeta Arrakis, Paul Atreides descubre su destino como líder de los Fremen. Una saga de política, religión y ecología sin igual.",
                coverUrl = "https://picsum.photos/seed/book3/300/450",
                lightFileUrl = "https://example.com/dune-light.pdf",
                fullFileUrl = "https://example.com/dune-full.pdf",
                fileSizeLightMb = 3.1,
                fileSizeFullMb = 22.5,
            ),
            Book(
                id = "4",
                title = "Kotlin in Action",
                description = "Guía completa del lenguaje Kotlin para desarrolladores Java. Cubre desde fundamentos hasta características avanzadas de la plataforma JVM.",
                coverUrl = "https://picsum.photos/seed/book4/300/450",
                lightFileUrl = "https://example.com/kotlin-light.pdf",
                fullFileUrl = "https://example.com/kotlin-full.pdf",
                fileSizeLightMb = 2.0,
                fileSizeFullMb = 15.9,
            ),
            Book(
                id = "5",
                title = "1984",
                description = "La distopía clásica de George Orwell en la que el Gran Hermano vigila a todos. Un retrato escalofriante del totalitarismo y el control de la mente.",
                coverUrl = "https://picsum.photos/seed/book5/300/450",
                lightFileUrl = "https://example.com/1984-light.pdf",
                fullFileUrl = "https://example.com/1984-full.pdf",
                fileSizeLightMb = 1.2,
                fileSizeFullMb = 8.6,
            ),
            Book(
                id = "6",
                title = "Design Patterns",
                description = "Los 23 patrones de diseño del Gang of Four. Soluciones reutilizables a problemas recurrentes en el diseño de software orientado a objetos.",
                coverUrl = "https://picsum.photos/seed/book6/300/450",
                lightFileUrl = "https://example.com/patterns-light.pdf",
                fullFileUrl = "https://example.com/patterns-full.pdf",
                fileSizeLightMb = 2.7,
                fileSizeFullMb = 19.3,
            ),
            Book(
                id = "7",
                title = "Fundación",
                description = "Isaac Asimov narra la caída del Imperio Galáctico y el plan de Hari Seldon para acortar los siglos de oscuridad mediante la psicohistoria.",
                coverUrl = "https://picsum.photos/seed/book7/300/450",
                lightFileUrl = "https://example.com/foundation-light.pdf",
                fullFileUrl = "https://example.com/foundation-full.pdf",
                fileSizeLightMb = 1.9,
                fileSizeFullMb = 13.2,
            ),
            Book(
                id = "8",
                title = "The Pragmatic Programmer",
                description = "Andrew Hunt y David Thomas comparten las mejores prácticas para el desarrollo de software, desde la filosofía del programador hasta técnicas concretas.",
                coverUrl = "https://picsum.photos/seed/book8/300/450",
                lightFileUrl = "https://example.com/pragmatic-light.pdf",
                fullFileUrl = "https://example.com/pragmatic-full.pdf",
                fileSizeLightMb = 2.5,
                fileSizeFullMb = 16.8,
            ),
        )
    }
}
