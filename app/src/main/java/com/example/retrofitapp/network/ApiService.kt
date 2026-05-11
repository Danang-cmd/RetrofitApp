package com.example.retrofitapp.network

import com.example.retrofitapp.model.LoginRequest
import com.example.retrofitapp.model.LoginResponse
import com.example.retrofitapp.model.PasienResponse
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @POST("api/login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    @GET("api/pasien")
    fun getPasien(
        @Header("Authorization") token: String
  ): Call<PasienResponse>
}
