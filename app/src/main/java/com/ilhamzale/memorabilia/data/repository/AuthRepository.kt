package com.ilhamzale.memorabilia.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import com.ilhamzale.memorabilia.common.model.User
import kotlinx.coroutines.tasks.await

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(name: String, email: String, password: String): Result<User>
    suspend fun logout()
    suspend fun isLoggedIn(): Boolean
    suspend fun getCurrentUser(): User?
}

class AuthRepositoryImpl(
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthRepository {
    
    override suspend fun login(email: String, password: String): Result<User> {
        return try {
            val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
            val firebaseUser = result.user
            
            if (firebaseUser != null) {
                val user = User(
                    uid = firebaseUser.uid,
                    email = firebaseUser.email.orEmpty(),
                    displayName = firebaseUser.displayName.orEmpty(),
                    photoUrl = firebaseUser.photoUrl?.toString()
                )
                Result.success(user)
            } else {
                Result.failure(Exception("Login gagal"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun register(name: String, email: String, password: String): Result<User> {
        return try {
            // Create Firebase Auth user
            val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            val firebaseUser = result.user
            
            if (firebaseUser != null) {
                // Update display name
                val profileUpdate = UserProfileChangeRequest.Builder()
                    .setDisplayName(name)
                    .build()
                firebaseUser.updateProfile(profileUpdate).await()
                
                // Create user document in Firestore
                val user = User(
                    uid = firebaseUser.uid,
                    email = email,
                    displayName = name
                )
                
                firestore.collection("users")
                    .document(firebaseUser.uid)
                    .set(user)
                    .await()
                
                Result.success(user)
            } else {
                Result.failure(Exception("Registrasi gagal"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun logout() {
        try {
            firebaseAuth.signOut()
        } catch (e: Exception) {
            throw e
        }
    }
    
    override suspend fun isLoggedIn(): Boolean {
        val firebaseUser = firebaseAuth.currentUser ?: return false
        
        return try {
            // Reload user data from Firebase server to check if account still exists
            firebaseUser.reload().await()
            
            // After reload, check if user is still valid
            firebaseAuth.currentUser != null
        } catch (e: Exception) {
            // If reload fails (user deleted, disabled, or token revoked), sign out locally
            firebaseAuth.signOut()
            false
        }
    }
    
    override suspend fun getCurrentUser(): User? {
        return try {
            val firebaseUser = firebaseAuth.currentUser
            
            if (firebaseUser != null) {
                // Try to get user data from Firestore first
                val userDoc = firestore.collection("users")
                    .document(firebaseUser.uid)
                    .get()
                    .await()
                
                val user = userDoc.toObject(User::class.java)
                
                // If not in Firestore, create from Firebase Auth
                user ?: User(
                    uid = firebaseUser.uid,
                    email = firebaseUser.email.orEmpty(),
                    displayName = firebaseUser.displayName.orEmpty(),
                    photoUrl = firebaseUser.photoUrl?.toString()
                )
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}
