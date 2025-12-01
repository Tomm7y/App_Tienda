package com.example.app_tienda.data.repository

class AuthRepositoryImpl : AuthRepository {

    override suspend fun login(email: String, password: String): Boolean {

        // → Más adelante aquí conectaremos Retrofit o Room

        return email == "admin@admin.com" && password == "123456"
    }
}