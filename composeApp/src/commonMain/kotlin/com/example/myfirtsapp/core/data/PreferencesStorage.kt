package com.example.myfirtsapp.core.data

import kotlinx.coroutines.flow.Flow

interface PreferencesStorage {
    fun getUserName(): Flow<String?>
    fun getLanguage(): Flow<String>
    fun getSessionCount(): Flow<Int>
    fun getLightDownloads(): Flow<Int>
    fun getFullDownloads(): Flow<Int>
    fun getDownloadErrors(): Flow<Int>
    fun getLastDownloadedBook(): Flow<String?>
    fun getStorageUsedMb(): Flow<Double>

    suspend fun saveUserName(name: String)
    suspend fun saveLanguage(language: String)
    suspend fun incrementSessionCount()
    suspend fun incrementLightDownloads()
    suspend fun incrementFullDownloads()
    suspend fun incrementDownloadErrors()
    suspend fun saveLastDownloadedBook(title: String)
    suspend fun addStorageUsedMb(mb: Double)
    suspend fun clearSession()
}
