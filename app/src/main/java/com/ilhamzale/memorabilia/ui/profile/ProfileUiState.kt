package com.ilhamzale.memorabilia.ui.profile

import com.ilhamzale.memorabilia.common.model.User

data class ProfileUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val isDarkMode: Boolean = false,
    val isLoggedOut: Boolean = false,
    val error: String? = null
)
