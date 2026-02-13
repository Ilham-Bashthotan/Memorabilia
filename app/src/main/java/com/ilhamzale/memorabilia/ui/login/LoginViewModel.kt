package com.ilhamzale.memorabilia.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilhamzale.memorabilia.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email, errorMessage = null) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password, errorMessage = null) }
    }

    fun togglePasswordVisibility() {
        _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun login() {
        val currentState = _uiState.value
        
        if (!currentState.isFormValid) {
            _uiState.update { it.copy(errorMessage = "Email dan password harus diisi") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            
            try {
                val result = authRepository.login(currentState.email, currentState.password)
                
                if (result.isSuccess) {
                    _uiState.update { it.copy(isLoading = false, isLoginSuccess = true) }
                } else {
                    val errorMsg = result.exceptionOrNull()?.message?.lowercase() ?: ""
                    val errorMessage = when {
                        errorMsg.contains("credential") || 
                        errorMsg.contains("password") ||
                        errorMsg.contains("invalid") ||
                        errorMsg.contains("wrong") -> 
                            "Email atau password salah"
                        errorMsg.contains("network") || 
                        errorMsg.contains("internet") ||
                        errorMsg.contains("connection") -> 
                            "Koneksi internet bermasalah"
                        errorMsg.contains("user not found") ||
                        errorMsg.contains("no user") ||
                        errorMsg.contains("user-not-found") -> 
                            "Email tidak terdaftar"
                        errorMsg.contains("disabled") -> 
                            "Akun telah dinonaktifkan"
                        errorMsg.contains("too-many-requests") ||
                        errorMsg.contains("too many") -> 
                            "Terlalu banyak percobaan, coba lagi nanti"
                        else -> "Login gagal, silakan coba lagi"
                    }
                    _uiState.update { 
                        it.copy(
                            isLoading = false, 
                            errorMessage = errorMessage
                        ) 
                    }
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false, 
                        errorMessage = "Terjadi kesalahan: ${e.message}"
                    ) 
                }
            }
        }
    }

    fun resetLoginState() {
        _uiState.update { it.copy(isLoginSuccess = false, errorMessage = null) }
    }
}
