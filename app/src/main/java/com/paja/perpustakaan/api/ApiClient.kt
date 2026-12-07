package com.paja.perpustakaan.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {
    // Emulator Android Studio: 10.0.2.2 mengarah ke localhost laptop.
    // Jika memakai HP fisik, ganti dengan IP LAN laptop, misalnya http://192.168.1.5/uts_perpustakaan/api/
    private const val BASE_URL = "http://10.0.2.2/uts_perpustakaan/api/"

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .build()

    val service: PerpustakaanApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PerpustakaanApi::class.java)
    }
}
