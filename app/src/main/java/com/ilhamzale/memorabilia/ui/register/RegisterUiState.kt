package com.ilhamzale.memorabilia.ui.register

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isTermsAccepted: Boolean = false,
    val isPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val isRegisterSuccess: Boolean = false,
    val errorMessage: String? = null
) {
    val isPasswordMatch: Boolean
        get() = password == confirmPassword

    val isFormValid: Boolean
        get() = name.isNotBlank() &&
                email.isNotBlank() &&
                password.isNotBlank() &&
                confirmPassword.isNotBlank() &&
                isPasswordMatch &&
                isTermsAccepted
    
    val showPasswordMismatchError: Boolean
        get() = password.isNotEmpty() && confirmPassword.isNotEmpty() && !isPasswordMatch
}
