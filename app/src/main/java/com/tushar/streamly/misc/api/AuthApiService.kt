package com.tushar.streamly.misc.api

import com.tushar.streamly.misc.data.ApiResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.*

interface AuthApiService {
    @Multipart
    @POST("register") // Endpoint
    fun registerUser(
        @Part("username") username: RequestBody,
        @Part("email") email: RequestBody,
        @Part("password") password: RequestBody,
        @Part avatar: MultipartBody.Part,
        @Part coverImage: MultipartBody.Part?
    ): Call<ApiResponse>
}
