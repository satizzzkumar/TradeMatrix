package com.snv.tradematrix.feature_login.data.mapper

import com.snv.tradematrix.feature_login.data.local.UserSessionEntity
import com.snv.tradematrix.feature_login.domain.model.LoginType
import com.snv.tradematrix.feature_login.domain.model.UserSession

fun UserSessionEntity.toDomain(): UserSession {
    return UserSession(
        id = id,
        email = email,
        isLoggedIn = isLoggedIn,
        loginType = loginType?.let(LoginType::valueOf),
        isBrokerConnected = isBrokerConnected,
        brokerUserId = brokerUserId,
        brokerName = brokerName
    )
}

fun UserSession.toEntity(): UserSession {
    return UserSession(
        id = id,
        email = email,
        isLoggedIn = isLoggedIn,
        loginType = loginType,
        isBrokerConnected = isBrokerConnected,
        brokerUserId = brokerUserId,
        brokerName = brokerName
    )
}

fun UserSession.toEntityModel(): UserSessionEntity {
    return UserSessionEntity(
        id = id,
        email = email,
        isLoggedIn = isLoggedIn,
        loginType = loginType?.name,
        isBrokerConnected = isBrokerConnected,
        brokerUserId = brokerUserId,
        brokerName = brokerName
    )
}