package com.ilhamzale.memorabilia.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.ilhamzale.memorabilia.common.model.User
import kotlinx.coroutines.tasks.await

interface UserRepository {
    suspend fun getCurrentUser(): User?
    suspend fun updateUserProfile(user: User): Result<User>
    suspend fun getUserById(uid: String): User?
}

class UserRepositoryImpl(
    private val authRepository: AuthRepository,
    private val firestore: FirebaseFirestore
) : UserRepository {
    
    override suspend fun getCurrentUser(): User? {
        return authRepository.getCurrentUser()
    }
    
    override suspend fun updateUserProfile(user: User): Result<User> {
        return try {
            firestore.collection("users")
                .document(user.uid)
                .set(user)
                .await()
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getUserById(uid: String): User? {
        return try {
            val userDoc = firestore.collection("users")
                .document(uid)
                .get()
                .await()
            
            userDoc.toObject(User::class.java)
        } catch (e: Exception) {
            null
        }
    }
}