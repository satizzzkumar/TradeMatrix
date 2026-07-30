package com.snv.tradematrix.feature_dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.snv.tradematrix.feature_login.domain.model.UserSession
import com.snv.tradematrix.feature_login.domain.repository.LoginRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val loginRepository: LoginRepository
) : ViewModel() {

    val userSession: StateFlow<UserSession?> =
        loginRepository.getUserSession().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
    fun logout(){
        viewModelScope.launch {
            loginRepository.logout()
        }
    }
}