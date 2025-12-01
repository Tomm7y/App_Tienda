package com.example.app_tienda.domain.usecases

import com.example.app_tienda.data.repository.AuthRepository

class LoginUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): Boolean {
        return repo.login(email, password)
    }
}