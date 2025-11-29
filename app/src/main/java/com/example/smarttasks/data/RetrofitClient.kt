package com.example.smarttasks.data

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.smarttasks.data.UthTaskApiService.Companion.BASE_URL

//Singleton Retrofit

object RetrofitClient {

    private val logging = HttpLoggingInterceptor().apply {
        // Chỉ log khi không phải production để bảo mật và hiệu suất
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService: UthTaskApiService by lazy {
        retrofit.create(UthTaskApiService::class.java)
    }
}