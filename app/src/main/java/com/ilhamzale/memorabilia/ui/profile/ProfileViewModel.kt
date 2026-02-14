package com.ilhamzale.memorabilia.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilhamzale.memorabilia.data.datastore.ThemePreferences
import com.ilhamzale.memorabilia.data.repository.AuthRepository
import com.ilhamzale.memorabilia.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val userRepository: UserRepository,
    private val authRepository: AuthRepository,
    private val themePreferences: ThemePreferences
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadUserProfile()
        observeDarkMode()
    }
    
    private fun observeDarkMode() {
        viewModelScope.launch {
            try {
                themePreferences.isDarkMode.collect { isDark ->
                    _uiState.update { it.copy(isDarkMode = isDark) }
                }
            } catch (_: Exception) {}
        }
    }

    fun loadUserProfile() {
        viewModelScope.launch {
            val isInitialLoad = _uiState.value.user == null
            if (isInitialLoad) {
                _uiState.update { it.copy(isLoading = true, error = null) }
            }
            
            try {
                val user = userRepository.getCurrentUser()
                
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        user = user
                    )
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Terjadi kesalahan"
                    )
                }
            }
        }
    }

    fun onDarkModeToggle(enabled: Boolean) {
        viewModelScope.launch {
            themePreferences.setDarkMode(enabled)
        }
    }

    fun onLogout() {
        viewModelScope.launch {
            authRepository.logout()
            _uiState.update { it.copy(isLoggedOut = true) }
        }
    }
}
