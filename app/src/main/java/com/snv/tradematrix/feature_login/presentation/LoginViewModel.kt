package com.snv.tradematrix.feature_login.presentation

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.snv.tradematrix.feature_login.data.GoogleAuthUiProvider
import com.snv.tradematrix.feature_login.data.remote.KiteBackendApi
import com.snv.tradematrix.feature_login.data.remote.KiteTokenExchangeRequest
import com.snv.tradematrix.feature_login.domain.model.LoginType
import com.snv.tradematrix.feature_login.domain.model.UserSession
import com.snv.tradematrix.feature_login.domain.repository.LoginRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed interface LoginEvent {
    data class OpenKiteLogin(val loginUrl: String) : LoginEvent
    data object NavigateToDashboard : LoginEvent
}

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val googleAuthUiProvider: GoogleAuthUiProvider,
    private val kiteBackendApi: KiteBackendApi,
    private val loginRepository: LoginRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<LoginEvent>()
    val events: SharedFlow<LoginEvent> = _events.asSharedFlow()

    fun startKiteLogin() {
        viewModelScope.launch {
            _uiState.value = LoginUiState(isLoading = true)

            runCatching {
                kiteBackendApi.getLoginUrl()
            }.onSuccess { response ->
                if (response.success && !response.loginUrl.isNullOrBlank()) {
                    _uiState.value = LoginUiState(isLoading = false)
                    _events.emit(LoginEvent.OpenKiteLogin(response.loginUrl))
                } else {
                    _uiState.value = LoginUiState(
                        isLoading = false,
                        error = response.message
                    )
                }
            }.onFailure { throwable ->
                _uiState.value = LoginUiState(
                    isLoading = false,
                    error = throwable.message ?: "Unable to load Kite login URL"
                )
            }
        }
    }

    fun signInWithGoogle(activity: Activity) {
        viewModelScope.launch {
            _uiState.value = LoginUiState(isLoading = true)

            val result = googleAuthUiProvider.signIn(activity)
            result.fold(
                onSuccess = { email ->
                    loginRepository.saveUserSession(
                        UserSession(
                            email = email,
                            isLoggedIn = true,
                            loginType = LoginType.GOOGLE_MANUAL,
                            isBrokerConnected = false,
                            brokerUserId = null,
                            brokerName = null
                        )
                    )
                    _uiState.value = LoginUiState(isLoading = false)
                    _events.emit(LoginEvent.NavigateToDashboard)
                },
                onFailure = { throwable ->
                    _uiState.value = LoginUiState(
                        isLoading = false,
                        error = throwable.message ?: "Google sign-in failed"
                    )
                }
            )
        }
    }

    fun onKiteCallbackReceived(
        requestToken: String?,
        status: String?
    ) {
        if (status != null && status != "success") {
            _uiState.value = LoginUiState(
                isLoading = false,
                error = "Kite authorization failed"
            )
            return
        }

        if (requestToken.isNullOrBlank()) {
            _uiState.value = LoginUiState(
                isLoading = false,
                error = "request_token not found"
            )
            return
        }

        exchangeRequestToken(requestToken)
    }

    private fun exchangeRequestToken(requestToken: String) {
        viewModelScope.launch {
            _uiState.value = LoginUiState(isLoading = true)

            runCatching {
                kiteBackendApi.exchangeToken(
                    KiteTokenExchangeRequest(requestToken = requestToken)
                )
            }.onSuccess { response ->
                if (response.success && !response.accessToken.isNullOrBlank()) {
                    loginRepository.saveUserSession(
                        UserSession(
                            email = null,
                            isLoggedIn = true,
                            loginType = LoginType.KITE,
                            isBrokerConnected = true,
                            brokerUserId = response.userId,
                            brokerName = "Kite"
                        )
                    )
                    _uiState.value = LoginUiState(isLoading = false)
                    _events.emit(LoginEvent.NavigateToDashboard)
                } else {
                    _uiState.value = LoginUiState(
                        isLoading = false,
                        error = response.message
                    )
                }
            }.onFailure { throwable ->
                _uiState.value = LoginUiState(
                    isLoading = false,
                    error = throwable.message ?: "Unable to complete Kite login"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}