package com.example.myfirtsapp

import com.example.myfirtsapp.core.data.PreferencesStorage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel de la aplicación. Singleton compartido entre todas las pantallas
 * post-login. Gestiona el usuario activo, el idioma y el logout.
 */
class AppViewModel(private val preferences: PreferencesStorage) {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    val userName: StateFlow<String> = preferences.getUserName()
        .map { it ?: "" }
        .stateIn(scope, SharingStarted.Eagerly, "")

    val language: StateFlow<String> = preferences.getLanguage()
        .stateIn(scope, SharingStarted.Eagerly, "es")

    /** null = cargando, false = no logueado, true = logueado */
    val isLoggedIn: StateFlow<Boolean?> = preferences.getUserName()
        .map { name -> if (name == null) false else name.isNotBlank() }
        .stateIn(scope, SharingStarted.Eagerly, null)

    fun setLanguage(lang: String) {
        scope.launch { preferences.saveLanguage(lang) }
    }

    fun logout() {
        scope.launch { preferences.clearSession() }
    }
}
