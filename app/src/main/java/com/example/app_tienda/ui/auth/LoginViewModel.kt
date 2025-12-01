package com.example.app_tienda.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_tienda.data.repository.AuthRepositoryImpl
import com.example.app_tienda.domain.usecases.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val loginUseCase = LoginUseCase(AuthRepositoryImpl())

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state

    fun onEmailChange(newValue: String) {
        _state.update { it.copy(email = newValue) }
    }

    fun onPasswordChange(newValue: String) {
        _state.update { it.copy(password = newValue) }
    }

    fun login() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }

            val result = loginUseCase(
                _state.value.email,
                _state.value.password
            )

            if (result) {
                _state.update { it.copy(isLoading = false, loginSuccess = true) }
            } else {
                _state.update { it.copy(isLoading = false, errorMessage = "Credenciales incorrectas") }
            }
        }
    }
}