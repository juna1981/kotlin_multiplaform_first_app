package com.example.myfirtsapp.core.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/** Implementación en memoria para plataformas web (JS/WasmJS) sin persistencia. */
class InMemoryPreferences : PreferencesStorage {
    private val userName = MutableStateFlow<String?>(null)
    private val language = MutableStateFlow("es")
    private val sessionCount = MutableStateFlow(0)
    private val lightDownloads = MutableStateFlow(0)
    private val fullDownloads = MutableStateFlow(0)
    private val downloadErrors = MutableStateFlow(0)
    private val lastDownloadedBook = MutableStateFlow<String?>(null)
    private val storageUsedMb = MutableStateFlow(0.0)

    override fun getUserName(): Flow<String?> = userName
    override fun getLanguage(): Flow<String> = language
    override fun getSessionCount(): Flow<Int> = sessionCount
    override fun getLightDownloads(): Flow<Int> = lightDownloads
    override fun getFullDownloads(): Flow<Int> = fullDownloads
    override fun getDownloadErrors(): Flow<Int> = downloadErrors
    override fun getLastDownloadedBook(): Flow<String?> = lastDownloadedBook
    override fun getStorageUsedMb(): Flow<Double> = storageUsedMb

    override suspend fun saveUserName(name: String) { userName.value = name }
    override suspend fun saveLanguage(lang: String) { language.value = lang }
    override suspend fun incrementSessionCount() { sessionCount.value++ }
    override suspend fun incrementLightDownloads() { lightDownloads.value++ }
    override suspend fun incrementFullDownloads() { fullDownloads.value++ }
    override suspend fun incrementDownloadErrors() { downloadErrors.value++ }
    override suspend fun saveLastDownloadedBook(title: String) { lastDownloadedBook.value = title }
    override suspend fun addStorageUsedMb(mb: Double) { storageUsedMb.value += mb }
    override suspend fun clearSession() { userName.value = null }
}
