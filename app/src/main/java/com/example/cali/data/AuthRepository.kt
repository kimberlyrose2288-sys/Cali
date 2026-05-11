package com.example.cali.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.tasks.await

object AuthRepository {

    private val auth = FirebaseAuth.getInstance()
    
    private val _userName = MutableStateFlow<String>(auth.currentUser?.displayName ?: "Guest")
    val userName: StateFlow<String> = _userName

    suspend fun signup(
        name: String,
        email: String,
        password: String
    ): Result<Unit> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val profileUpdates = UserProfileChangeRequest.Builder()
                .setDisplayName(name)
                .build()

            result.user?.updateProfile(profileUpdates)?.await()
            _userName.value = name
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun login(
        email: String,
        password: String
    ): Result<Unit> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            _userName.value = result.user?.displayName ?: "Explorer"
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun logout() {
        auth.signOut()
        _userName.value = "Guest"
    }
}
