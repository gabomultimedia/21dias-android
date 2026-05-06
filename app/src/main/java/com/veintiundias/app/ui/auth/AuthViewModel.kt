package com.veintiundias.app.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.data.repository.AuthRepository
import com.veintiundias.app.domain.models.AuthResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _loginState = MutableStateFlow(AuthState())
    val loginState: StateFlow<AuthState> = _loginState.asStateFlow()

    private val _registerState = MutableStateFlow(AuthState())
    val registerState: StateFlow<AuthState> = _registerState.asStateFlow()

    val isLoggedIn: StateFlow<Boolean> = authRepository.token
        .map { it != null }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = AuthState(isLoading = true)
            when (val result = authRepository.login(email, password)) {
                is ApiResult.Success -> {
                    _loginState.value = AuthState(success = true)
                }
                is ApiResult.Error -> {
                    _loginState.value = AuthState(error = result.message)
                }
                is ApiResult.Loading -> {}
            }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _registerState.value = AuthState(isLoading = true)
            when (val result = authRepository.register(name, email, password)) {
                is ApiResult.Success -> {
                    _registerState.value = AuthState(success = true)
                }
                is ApiResult.Error -> {
                    _registerState.value = AuthState(error = result.message)
                }
                is ApiResult.Loading -> {}
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
        }
    }

    fun clearLoginError() {
        _loginState.value = _loginState.value.copy(error = null)
    }

    fun clearRegisterError() {
        _registerState.value = _registerState.value.copy(error = null)
    }
}