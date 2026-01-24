package com.ilhamzale.memorabilia.data.repository

import com.ilhamzale.memorabilia.common.model.User

interface UserRepository {
    suspend fun getCurrentUser(): User?
}

class UserRepositoryImpl : UserRepository {
    override suspend fun getCurrentUser(): User {
        return User(uid = "user123", displayName = "Ilham Zale")
    }
}