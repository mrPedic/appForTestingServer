package com.example.appfortestingserver

import retrofit2.http.GET

interface PingService {
    @GET("/test/ping")
    suspend fun ping(): String
}
