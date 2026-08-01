package com.snv.tradematrix.feature_login.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface KiteBackendApi {

    @GET("kite/login-url")
    suspend fun getLoginUrl(): KiteLoginUrlResponse

    @POST("kite/exchange-token")
    suspend fun exchangeToken(
        @Body request: KiteTokenExchangeRequest
    ): KiteTokenExchangeResponse
}