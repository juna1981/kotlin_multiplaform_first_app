package com.example.myfirtsapp.features.auth.domain.repository

interface AuthRepository {
    /** Valida credenciales (simulado: siempre devuelve true si los campos no están vacíos). */
    suspend fun login(name: String, password: String): Boolean
}
