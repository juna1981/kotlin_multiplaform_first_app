package com.example.myfirtsapp.core.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import okio.Path.Companion.toPath

/**
 * Implementación de [PreferencesStorage] con DataStore para Android, iOS y JVM Desktop.
 * Recibe la ruta del archivo como parámetro para que cada plataforma la provea.
 */
class DataStorePreferences(filePath: String) : PreferencesStorage {

    private val dataStore: DataStore<Preferences> = PreferenceDataStoreFactory.createWithPath(
        produceFile = { filePath.toPath() }
    )

    companion object {
        val KEY_USER_NAME       = stringPreferencesKey("user_name")
        val KEY_LANGUAGE        = stringPreferencesKey("language")
        val KEY_SESSION_COUNT   = intPreferencesKey("session_count")
        val KEY_LIGHT_DOWNLOADS = intPreferencesKey("light_downloads")
        val KEY_FULL_DOWNLOADS  = intPreferencesKey("full_downloads")
        val KEY_DOWNLOAD_ERRORS = intPreferencesKey("download_errors")
        val KEY_LAST_BOOK       = stringPreferencesKey("last_book")
        val KEY_STORAGE_MB      = stringPreferencesKey("storage_mb")  // stored as string to support Double
    }

    override fun getUserName(): Flow<String?> =
        dataStore.data.map { it[KEY_USER_NAME] }

    override fun getLanguage(): Flow<String> =
        dataStore.data.map { it[KEY_LANGUAGE] ?: "es" }

    override fun getSessionCount(): Flow<Int> =
        dataStore.data.map { it[KEY_SESSION_COUNT] ?: 0 }

    override fun getLightDownloads(): Flow<Int> =
        dataStore.data.map { it[KEY_LIGHT_DOWNLOADS] ?: 0 }

    override fun getFullDownloads(): Flow<Int> =
        dataStore.data.map { it[KEY_FULL_DOWNLOADS] ?: 0 }

    override fun getDownloadErrors(): Flow<Int> =
        dataStore.data.map { it[KEY_DOWNLOAD_ERRORS] ?: 0 }

    override fun getLastDownloadedBook(): Flow<String?> =
        dataStore.data.map { it[KEY_LAST_BOOK] }

    override fun getStorageUsedMb(): Flow<Double> =
        dataStore.data.map { it[KEY_STORAGE_MB]?.toDoubleOrNull() ?: 0.0 }

    override suspend fun saveUserName(name: String) {
        dataStore.edit { it[KEY_USER_NAME] = name }
    }

    override suspend fun saveLanguage(language: String) {
        dataStore.edit { it[KEY_LANGUAGE] = language }
    }

    override suspend fun incrementSessionCount() {
        dataStore.edit { prefs ->
            prefs[KEY_SESSION_COUNT] = (prefs[KEY_SESSION_COUNT] ?: 0) + 1
        }
    }

    override suspend fun incrementLightDownloads() {
        dataStore.edit { prefs ->
            prefs[KEY_LIGHT_DOWNLOADS] = (prefs[KEY_LIGHT_DOWNLOADS] ?: 0) + 1
        }
    }

    override suspend fun incrementFullDownloads() {
        dataStore.edit { prefs ->
            prefs[KEY_FULL_DOWNLOADS] = (prefs[KEY_FULL_DOWNLOADS] ?: 0) + 1
        }
    }

    override suspend fun incrementDownloadErrors() {
        dataStore.edit { prefs ->
            prefs[KEY_DOWNLOAD_ERRORS] = (prefs[KEY_DOWNLOAD_ERRORS] ?: 0) + 1
        }
    }

    override suspend fun saveLastDownloadedBook(title: String) {
        dataStore.edit { it[KEY_LAST_BOOK] = title }
    }

    override suspend fun addStorageUsedMb(mb: Double) {
        dataStore.edit { prefs ->
            val current = prefs[KEY_STORAGE_MB]?.toDoubleOrNull() ?: 0.0
            prefs[KEY_STORAGE_MB] = (current + mb).toString()
        }
    }

    override suspend fun clearSession() {
        dataStore.edit { prefs ->
            prefs.remove(KEY_USER_NAME)
            // Las estadísticas se mantienen entre sesiones
        }
    }
}
