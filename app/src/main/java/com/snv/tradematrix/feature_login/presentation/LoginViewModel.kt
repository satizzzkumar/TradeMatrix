package com.snv.tradematrix.feature_login.presentation

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.snv.tradematrix.feature_login.data.GoogleAuthUiProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LoginUiState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val googleAuthUiProvider: GoogleAuthUiProvider
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun signInWithGoogle(activity: Activity) {
        viewModelScope.launch {
            _uiState.value = LoginUiState(isLoading = true)

            val result = googleAuthUiProvider.signIn(activity)
            _uiState.value = result.fold(
                onSuccess = { LoginUiState(isLoggedIn = true) },
                onFailure = { LoginUiState(error = it.message ?: "Google sign-in failed") }
            )
        }
    }
}