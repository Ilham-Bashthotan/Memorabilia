package com.ilhamzale.memorabilia.ui.editProfile

data class EditProfileUiState(
    val userName: String = "",
    val email: String = "",
    val photoUri: String? = null,
    val originalPhotoUrl: String? = null,
    val isLoading: Boolean = false,
    val isSaveSuccess: Boolean = false,
    val errorMessage: String? = null,
    val uploadProgress: String? = null,
    val showImagePicker: Boolean = false
) {
    val isFormValid: Boolean
        get() = userName.isNotBlank()

    val isNewLocalImage: Boolean
        get() = photoUri != null && photoUri != originalPhotoUrl && photoUri.startsWith("content://")
}
