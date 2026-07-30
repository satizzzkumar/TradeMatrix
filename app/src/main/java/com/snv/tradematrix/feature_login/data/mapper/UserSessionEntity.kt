package com.snv.tradematrix.feature_login.data.mapper

import com.snv.tradematrix.feature_login.data.local.UserSessionEntity
import com.snv.tradematrix.feature_login.domain.model.UserSession

fun UserSessionEntity.toDomain(): UserSession {
    return UserSession(
        id = id,
        email = email,
        isLoggedIn = isLoggedIn
    )
}

fun UserSession.toEntity(): UserSessionEntity {
    return UserSessionEntity(
        id = id,
        email = email,
        isLoggedIn = isLoggedIn
    )
}