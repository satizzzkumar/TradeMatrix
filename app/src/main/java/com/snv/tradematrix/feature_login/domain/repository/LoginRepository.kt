package com.snv.tradematrix.feature_login.domain.repository

import com.snv.tradematrix.feature_login.domain.model.UserSession
import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    suspend fun saveUserSession(userSession: UserSession)
    fun getUserSession(): Flow<UserSession?>
    suspend fun logout()
}