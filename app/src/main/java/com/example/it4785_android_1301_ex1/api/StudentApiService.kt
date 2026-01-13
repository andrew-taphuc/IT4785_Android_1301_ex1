package com.example.it4785_android_1301_ex1.api

import com.example.it4785_android_1301_ex1.model.Student
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface StudentApiService {
    @GET("students")
    suspend fun getStudents(): List<Student>
}

object RetrofitClient {
    private const val BASE_URL = "https://lebavui.io.vn/"

    val apiService: StudentApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(StudentApiService::class.java)
    }
}

