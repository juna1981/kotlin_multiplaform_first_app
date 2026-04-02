package com.example.myfirtsapp.features.auth.presentation

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.example.myfirtsapp.core.data.PreferencesStorage
import com.example.myfirtsapp.features.auth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface LoginUiState {
    data object Idle : LoginUiState
    data object Loading : LoginUiState
    data object Success : LoginUiState
    data class Error(val message: String) : LoginUiState
}

class LoginViewModel(
    private val authRepository: AuthRepository,
    private val preferences: PreferencesStorage,
) : ScreenModel {

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    val isButtonEnabled: StateFlow<Boolean> = combine(_name, _password) { n, p ->
        n.isNotBlank() && p.isNotBlank()
    }.stateIn(screenModelScope, SharingStarted.WhileSubscribed(5_000), false)

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onNameChange(value: String) { _name.value = value }
    fun onPasswordChange(value: String) { _password.value = value }

    fun login() {
        screenModelScope.launch {
            _uiState.value = LoginUiState.Loading
            val success = authRepository.login(_name.value, _password.value)
            if (success) {
                // Guardar sesión y contabilizar
                preferences.saveUserName(_name.value.trim())
                preferences.incrementSessionCount()
                _uiState.value = LoginUiState.Success
            } else {
                _uiState.value = LoginUiState.Error("Credenciales inválidas")
            }
        }
    }

    fun resetState() { _uiState.value = LoginUiState.Idle }
}
