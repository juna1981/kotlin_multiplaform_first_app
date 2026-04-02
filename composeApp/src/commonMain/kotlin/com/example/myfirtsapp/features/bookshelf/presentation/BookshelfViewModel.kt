package com.example.myfirtsapp.features.bookshelf.presentation

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.example.myfirtsapp.core.data.PreferencesStorage
import com.example.myfirtsapp.features.bookshelf.domain.model.Book
import com.example.myfirtsapp.features.bookshelf.domain.model.DownloadType
import com.example.myfirtsapp.features.bookshelf.domain.repository.BookRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

sealed interface BookshelfUiState {
    data object Loading : BookshelfUiState
    data class Success(val books: List<Book>) : BookshelfUiState
    data class Error(val message: String) : BookshelfUiState
}

sealed interface DownloadState {
    data object Idle : DownloadState
    data class Downloading(val bookId: String) : DownloadState
    data class Done(val message: String) : DownloadState
}

class BookshelfViewModel(
    private val bookRepository: BookRepository,
    private val preferences: PreferencesStorage,
) : ScreenModel {

    val uiState: StateFlow<BookshelfUiState> = bookRepository.getBooksStream()
        .map { BookshelfUiState.Success(it) }
        .stateIn(
            scope = screenModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = BookshelfUiState.Loading
        )

    private val _isGridView = MutableStateFlow(false)
    val isGridView: StateFlow<Boolean> = _isGridView.asStateFlow()

    private val _downloadState = MutableStateFlow<DownloadState>(DownloadState.Idle)
    val downloadState: StateFlow<DownloadState> = _downloadState.asStateFlow()

    fun toggleViewMode() {
        _isGridView.value = !_isGridView.value
    }

    fun download(book: Book, type: DownloadType) {
        if (_downloadState.value is DownloadState.Downloading) return

        screenModelScope.launch {
            _downloadState.value = DownloadState.Downloading(book.id)

            // Simular descarga con delay
            delay(1_500)

            try {
                // Actualizar contadores según el tipo
                when (type) {
                    DownloadType.LIGHT -> {
                        preferences.incrementLightDownloads()
                        preferences.addStorageUsedMb(book.fileSizeLightMb)
                    }
                    DownloadType.FULL -> {
                        preferences.incrementFullDownloads()
                        preferences.addStorageUsedMb(book.fileSizeFullMb)
                    }
                }

                // Guardar último libro descargado con fecha/hora
                val now = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
                val dateStr = "%02d/%02d/%04d %02d:%02d".format(
                    now.dayOfMonth, now.monthNumber, now.year, now.hour, now.minute
                )
                preferences.saveLastDownloadedBook("${book.title} ($dateStr)")
                bookRepository.incrementDownloadCount(book.id, type)

                _downloadState.value = DownloadState.Done("✓ ${book.title}")
            } catch (e: Exception) {
                // Registrar error
                preferences.incrementDownloadErrors()
                _downloadState.value = DownloadState.Done("✗ Error al descargar")
            }

            // Resetear estado tras mostrar el mensaje
            delay(2_500)
            _downloadState.value = DownloadState.Idle
        }
    }
}
