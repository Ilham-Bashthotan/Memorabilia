package com.ilhamzale.memorabilia.data.repository

import com.ilhamzale.memorabilia.common.model.User

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(name: String, email: String, password: String): Result<User>
    suspend fun logout()
    suspend fun isLoggedIn(): Boolean
    suspend fun getCurrentUser(): User?
}

class AuthRepositoryImpl : AuthRepository {
    
    // Dummy credentials
    companion object {
        private const val DUMMY_EMAIL = "user@gmail.com"
        private const val DUMMY_PASSWORD = "user123"
    }
    
    // Simulate login state with default logged-in user
    private var currentUser: User? = User(
        uid = "user_001",
        email = DUMMY_EMAIL,
        displayName = "Ilham Zale"
    )
    
    override suspend fun login(email: String, password: String): Result<User> {
        return if (email == DUMMY_EMAIL && password == DUMMY_PASSWORD) {
            val user = User(
                uid = "user_001",
                email = email,
                displayName = "Ilham Zale"
            )
            currentUser = user
            Result.success(user)
        } else {
            Result.failure(Exception("Email atau password salah"))
        }
    }
    
    override suspend fun register(name: String, email: String, password: String): Result<User> {
        // Simulate registration
        return if (email.isNotBlank() && password.length >= 6) {
            val user = User(
                uid = "user_${System.currentTimeMillis()}",
                email = email,
                displayName = name
            )
            currentUser = user
            Result.success(user)
        } else {
            Result.failure(Exception("Password minimal 6 karakter"))
        }
    }
    
    override suspend fun logout() {
        currentUser = null
    }
    
    override suspend fun isLoggedIn(): Boolean {
        return currentUser != null
    }
    
    override suspend fun getCurrentUser(): User? {
        return currentUser
    }
    
    // Method untuk update user dari UserRepository
    fun updateCurrentUser(user: User) {
        currentUser = user
    }
}
