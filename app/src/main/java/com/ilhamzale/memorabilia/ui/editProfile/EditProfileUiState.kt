package com.ilhamzale.memorabilia.ui.editProfile

data class EditProfileUiState(
    val userName: String = "",
    val email: String = "",
    val photoUri: String? = null,
    val isLoading: Boolean = false,
    val isSaveSuccess: Boolean = false,
    val errorMessage: String? = null,
    val showImagePicker: Boolean = false
) {
    val isFormValid: Boolean
        get() = userName.isNotBlank()
}
