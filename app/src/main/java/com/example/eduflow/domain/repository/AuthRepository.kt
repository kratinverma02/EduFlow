package com.example.eduflow.domain.repository

import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun registerWithEmail(email: String, password: String): Result<FirebaseUser?>
    suspend fun loginWithEmail(email: String, password: String): Result<FirebaseUser?>
    suspend fun firebaseAuthWithGoogle(idToken: String): Result<FirebaseUser?>
    fun getCurrentUser(): FirebaseUser?
    fun logout()
}