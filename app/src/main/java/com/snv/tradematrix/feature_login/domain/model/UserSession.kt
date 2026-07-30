package com.snv.tradematrix.feature_login.domain.model

data class UserSession (
    val id: Int = 1,
    val email: String,
    val isLoggedIn: Boolean
)