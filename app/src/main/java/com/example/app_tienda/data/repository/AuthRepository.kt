package com.example.app_tienda.data.repository


interface AuthRepository {
    suspend fun login(email: String, password: String): Boolean
}