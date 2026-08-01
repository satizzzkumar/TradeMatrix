package com.snv.tradematrix.feature_login.domain.model

data class UserSession(
    val id: Int = 1,
    val email: String? = null,
    val isLoggedIn: Boolean = false,
    val loginType: LoginType? = null,
    val isBrokerConnected: Boolean = false,
    val brokerUserId: String? = null,
    val brokerName: String? = null
)