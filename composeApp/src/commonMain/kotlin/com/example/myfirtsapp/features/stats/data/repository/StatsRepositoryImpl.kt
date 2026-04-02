package com.example.myfirtsapp.features.stats.data.repository

import com.example.myfirtsapp.core.data.PreferencesStorage
import com.example.myfirtsapp.features.bookshelf.domain.repository.BookRepository
import com.example.myfirtsapp.features.stats.domain.model.AppStats
import com.example.myfirtsapp.features.stats.domain.repository.StatsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

/** Combina datos de PreferencesStorage y BookRepository para generar las estadísticas. */
class StatsRepositoryImpl(
    private val preferences: PreferencesStorage,
    private val bookRepository: BookRepository,
) : StatsRepository {

    override fun getStats(): Flow<AppStats> = combine(
        preferences.getLightDownloads(),
        preferences.getFullDownloads(),
        preferences.getDownloadErrors(),
        preferences.getSessionCount(),
        preferences.getLanguage(),
        preferences.getStorageUsedMb(),
        preferences.getLastDownloadedBook(),
        bookRepository.getBooksStream(),
    ) { values ->
        val lightDownloads = values[0] as Int
        val fullDownloads  = values[1] as Int
        val errors         = values[2] as Int
        val sessions       = values[3] as Int
        @Suppress("UNCHECKED_CAST")
        val language       = values[4] as String
        val storageMb      = values[5] as Double
        val lastBook       = values[6] as? String

        @Suppress("UNCHECKED_CAST")
        val books = values[7] as List<com.example.myfirtsapp.features.bookshelf.domain.model.Book>
        val mostDownloaded = books.maxByOrNull { it.downloadCount }

        AppStats(
            totalDownloads = lightDownloads + fullDownloads,
            lightDownloads = lightDownloads,
            fullDownloads = fullDownloads,
            downloadErrors = errors,
            sessionCount = sessions,
            currentLanguage = language,
            storageUsedMb = storageMb,
            lastDownloadedBook = lastBook,
            mostDownloadedBook = if ((mostDownloaded?.downloadCount ?: 0) > 0) mostDownloaded?.title else null,
            mostDownloadedCount = mostDownloaded?.downloadCount ?: 0,
        )
    }
}
