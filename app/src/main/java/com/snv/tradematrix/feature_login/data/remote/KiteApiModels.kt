package com.snv.tradematrix.feature_login.data.remote

data class KiteLoginUrlResponse(
    val success: Boolean,
    val loginUrl: String? = null,
    val message: String
)

data class KiteTokenExchangeRequest(
    val requestToken: String
)

data class KiteTokenExchangeResponse(
    val success: Boolean,
    val accessToken: String? = null,
    val userId: String? = null,
    val userName: String? = null,
    val message: String
)