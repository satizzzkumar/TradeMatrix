package com.snv.tradematrix.feature_splash.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.snv.tradematrix.feature_login.domain.repository.LoginRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    loginRepository: LoginRepository
) : ViewModel() {

    val sessionState: StateFlow<SessionState> =
        loginRepository.getUserSession()
            .map { session ->
                when {
                    session == null -> SessionState.LoggedOut
                    session.isLoggedIn -> SessionState.LoggedIn
                    else -> SessionState.LoggedOut
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = SessionState.Checking
            )
}