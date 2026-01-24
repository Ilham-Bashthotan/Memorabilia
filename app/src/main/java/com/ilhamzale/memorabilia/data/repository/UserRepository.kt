package com.ilhamzale.memorabilia.data.repository

import com.ilhamzale.memorabilia.common.model.User

interface UserRepository {
    suspend fun getCurrentUser(): User?
    suspend fun updateUserProfile(user: User): Result<User>
}

class UserRepositoryImpl(
    private val authRepository: AuthRepository
) : UserRepository {
    
    override suspend fun getCurrentUser(): User? {
        return authRepository.getCurrentUser()
    }
    
    override suspend fun updateUserProfile(user: User): Result<User> {
        return try {
            // Update user in auth repository
            (authRepository as? AuthRepositoryImpl)?.updateCurrentUser(user)
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}