package com.example.myfirtsapp.data

import com.example.myfirtsapp.model.SessionUser

interface AuthRepository {
    fun login(identifier: String, password: String): Result<SessionUser>
}

class MockAuthRepository : AuthRepository {
    override fun login(identifier: String, password: String): Result<SessionUser> {
        val normalizedIdentifier = identifier.trim()
        if (normalizedIdentifier.isEmpty() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("Both fields are required."))
        }

        return Result.success(SessionUser(normalizedIdentifier))
    }
}
