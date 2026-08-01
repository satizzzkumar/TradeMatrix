package com.snv.tradematrix.feature_login.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.snv.tradematrix.feature_login.data.local.UserSessionDao
import com.snv.tradematrix.feature_login.data.mapper.toDomain
import com.snv.tradematrix.feature_login.data.mapper.toEntityModel
import com.snv.tradematrix.feature_login.domain.repository.LoginRepository
import com.snv.tradematrix.feature_login.domain.model.UserSession
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val userSessionDao: UserSessionDao,
    private val firebaseAuth: FirebaseAuth
) : LoginRepository {

    override suspend fun saveUserSession(userSession: UserSession) {
        userSessionDao.insertUserSession(userSession.toEntityModel())
    }

    override fun getUserSession(): Flow<UserSession?> {
        return userSessionDao.getUserSession().map { entity ->
            entity?.toDomain()
        }
    }

    override suspend fun logout() {
        firebaseAuth.signOut()
        userSessionDao.clearSession()
    }
}