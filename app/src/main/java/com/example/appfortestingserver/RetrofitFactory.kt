package com.example.appfortestingserver

import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory

object RetrofitFactory {
    fun create(baseUrl: String): PingService {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(ScalarsConverterFactory.create())
            .build()
            .create(PingService::class.java)
    }
}
