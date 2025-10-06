package com.example.eduflow.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduflow.data.repository.FirebaseAuthRepository
import com.google.firebase.auth.FirebaseUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthUiState(
    val loading: Boolean = false,
    val user: FirebaseUser? = null,
    val error: String? = null
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repo: FirebaseAuthRepository
): ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun register(email: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, error = null) }
            val result = repo.registerWithEmail(email.trim(), password.trim())
            result.fold(
                onSuccess = { user -> _uiState.update { AuthUiState(loading = false, user = user) }},
                onFailure = { e -> _uiState.update { AuthUiState(loading = false, error = e.message) } }
            )
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, error = null) }
            val result = repo.loginWithEmail(email.trim(), password.trim())
            result.fold(
                onSuccess = { user -> _uiState.update { AuthUiState(loading = false, user = user) }},
                onFailure = { e -> _uiState.update { AuthUiState(loading = false, error = e.message) } }
            )
        }
    }

    fun firebaseAuthWithGoogle(idToken: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, error = null) }
            val result = repo.firebaseAuthWithGoogle(idToken)
            result.fold(
                onSuccess = { user -> _uiState.update { AuthUiState(loading = false, user = user) }},
                onFailure = { e -> _uiState.update { AuthUiState(loading = false, error = e.message) } }
            )
        }
    }

    fun getCurrentUser() = repo.getCurrentUser()

    fun logout() = repo.logout()
}