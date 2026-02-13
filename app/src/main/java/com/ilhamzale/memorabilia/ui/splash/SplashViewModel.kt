package com.ilhamzale.memorabilia.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilhamzale.memorabilia.data.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<SplashUiState>(SplashUiState.Loading)
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    init {
        checkAuthState()
    }

    private fun checkAuthState() {
        viewModelScope.launch {
            try {
                delay(2000) // Splash delay
                
                val isLoggedIn = authRepository.isLoggedIn()
                _uiState.value = if (isLoggedIn) {
                    SplashUiState.NavigateToHome
                } else {
                    SplashUiState.NavigateToLogin
                }
            } catch (_: Exception) {
                _uiState.value = SplashUiState.NavigateToLogin
            }
        }
    }
}
