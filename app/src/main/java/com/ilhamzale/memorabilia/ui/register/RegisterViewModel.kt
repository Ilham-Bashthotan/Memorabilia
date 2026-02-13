package com.ilhamzale.memorabilia.ui.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilhamzale.memorabilia.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onNameChange(name: String) {
        _uiState.update { it.copy(name = name, errorMessage = null) }
    }

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email, errorMessage = null) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password, errorMessage = null) }
    }

    fun onConfirmPasswordChange(confirmPassword: String) {
        _uiState.update { it.copy(confirmPassword = confirmPassword, errorMessage = null) }
    }

    fun togglePasswordVisibility() {
        _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun toggleConfirmPasswordVisibility() {
        _uiState.update { it.copy(isConfirmPasswordVisible = !it.isConfirmPasswordVisible) }
    }

    fun onTermsAcceptedChange(accepted: Boolean) {
        _uiState.update { it.copy(isTermsAccepted = accepted) }
    }

    fun register() {
        val currentState = _uiState.value

        if (!currentState.isFormValid) {
            val errorMsg = when {
                currentState.name.isBlank() -> "Nama harus diisi"
                currentState.email.isBlank() -> "Email harus diisi"
                currentState.password.isBlank() -> "Password harus diisi"
                currentState.confirmPassword.isBlank() -> "Konfirmasi password harus diisi"
                !currentState.isPasswordMatch -> "Password tidak sama"
                !currentState.isTermsAccepted -> "Anda harus menyetujui syarat & ketentuan"
                else -> "Form tidak valid"
            }
            _uiState.update { it.copy(errorMessage = errorMsg) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            try {
                val result = authRepository.register(
                    name = currentState.name,
                    email = currentState.email,
                    password = currentState.password
                )

                if (result.isSuccess) {
                    _uiState.update { it.copy(isLoading = false, isRegisterSuccess = true) }
                } else {
                    val errorMessage = when {
                        result.exceptionOrNull()?.message?.contains("email already in use") == true -> 
                            "Email sudah terdaftar"
                        result.exceptionOrNull()?.message?.contains("weak-password") == true -> 
                            "Password terlalu lemah (minimal 6 karakter)"
                        result.exceptionOrNull()?.message?.contains("invalid-email") == true -> 
                            "Format email tidak valid"
                        result.exceptionOrNull()?.message?.contains("network") == true -> 
                            "Koneksi internet bermasalah"
                        else -> result.exceptionOrNull()?.message ?: "Registrasi gagal"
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

    fun resetRegisterState() {
        _uiState.update { it.copy(isRegisterSuccess = false, errorMessage = null) }
    }
}
