package com.ilhamzale.memorabilia.ui.editProfile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilhamzale.memorabilia.data.repository.AuthRepository
import com.ilhamzale.memorabilia.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class EditProfileViewModel(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditProfileUiState())
    val uiState: StateFlow<EditProfileUiState> = _uiState.asStateFlow()

    init {
        loadUserData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val currentUser = authRepository.getCurrentUser()
                if (currentUser != null) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            userName = currentUser.displayName,
                            email = currentUser.email,
                            photoUri = currentUser.photoUrl
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Gagal memuat data profil"
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Gagal memuat data profil"
                    ) 
                }
            }
        }
    }

    fun onNameChange(name: String) {
        if (name.length <= 50) {
            _uiState.update { it.copy(userName = name, errorMessage = null) }
        }
    }

    fun onPhotoUriChange(uri: String?) {
        _uiState.update { it.copy(photoUri = uri, errorMessage = null) }
    }

    fun saveProfile() {
        val currentState = _uiState.value

        if (!currentState.isFormValid) {
            _uiState.update { it.copy(errorMessage = "Nama tidak boleh kosong") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            try {
                val currentUser = authRepository.getCurrentUser()
                if (currentUser != null) {
                    val updatedUser = currentUser.copy(
                        displayName = currentState.userName,
                        photoUrl = currentState.photoUri
                    )
                    
                    val result = userRepository.updateUserProfile(updatedUser)
                    
                    if (result.isSuccess) {
                        _uiState.update { 
                            it.copy(
                                isLoading = false, 
                                isSaveSuccess = true,
                                errorMessage = null
                            ) 
                        }
                    } else {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = result.exceptionOrNull()?.message ?: "Gagal menyimpan profil"
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Terjadi kesalahan"
                    )
                }
            }
        }
    }

    fun resetSaveState() {
        _uiState.update { it.copy(isSaveSuccess = false) }
    }
}
