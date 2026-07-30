package com.snv.tradematrix.feature_login.data.repository

import com.snv.tradematrix.feature_login.data.local.UserSessionDao
import com.snv.tradematrix.feature_login.data.local.UserSessionEntity
import com.snv.tradematrix.feature_login.data.mapper.toDomain
import com.snv.tradematrix.feature_login.data.mapper.toEntity
import com.snv.tradematrix.feature_login.domain.model.UserSession
import com.snv.tradematrix.feature_login.domain.repository.LoginRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val userSessionDao: UserSessionDao
) : LoginRepository {
    override suspend fun saveUserSession(userSession: UserSession) {
        userSessionDao.insertUserSession(userSession.toEntity())
    }

    override fun getUserSession(): Flow<UserSession?> {
        return userSessionDao.getUserSession().map { entity ->
            entity?.toDomain()
        }
    }

    override suspend fun logout() {
        userSessionDao.insertUserSession(
            UserSessionEntity(
                id = 1,
                email = "",
                isLoggedIn = false
            )
        )
    }

}