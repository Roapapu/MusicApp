package com.diegoroa.musicapp.data.network

import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

object NetworkModule {
    // 1. REGLA DE ORO DE RETROFIT: La URL base SIEMPRE debe terminar en "/" y apuntar a la raíz del dominio
    private const val BASE_URL = "https://musicapi.pjasoft.com/"

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    val musicApiService: MusicApiService by lazy {
        retrofit.create(MusicApiService::class.java)
    }
}