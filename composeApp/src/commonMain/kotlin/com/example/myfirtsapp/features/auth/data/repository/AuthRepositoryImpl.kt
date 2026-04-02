package com.example.myfirtsapp.features.auth.data.repository

import com.example.myfirtsapp.features.auth.domain.repository.AuthRepository
import kotlinx.coroutines.delay

/** Repositorio de autenticación simulado (sin backend real). */
class AuthRepositoryImpl : AuthRepository {
    override suspend fun login(name: String, password: String): Boolean {
        // Simular latencia de red
        delay(600)
        return name.isNotBlank() && password.isNotBlank()
    }
}
