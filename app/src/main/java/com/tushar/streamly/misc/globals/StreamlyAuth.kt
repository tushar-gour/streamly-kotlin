package com.tushar.streamly.misc.globals

import com.tushar.streamly.misc.api.AuthApiService
import com.tushar.streamly.misc.data.ApiResponse
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.File

class StreamlyAuth {
    private val baseURL = "https://<backend>/api/v1/"
    private val api: AuthApiService

    init {
        val client = OkHttpClient.Builder().build()
        val retrofit = Retrofit.Builder()
            .baseUrl(baseURL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        api = retrofit.create(AuthApiService::class.java)
    }

    fun registerUser(
        username: String,
        email: String,
        password: String,
        avatarFile: File,
        coverImageFile: File? = null,
        onSuccess: (ApiResponse) -> Unit,
        onError: (String) -> Unit
    ) {
        val usernameBody = username.toRequestBody("text/plain".toMediaTypeOrNull())
        val emailBody = email.toRequestBody("text/plain".toMediaTypeOrNull())
        val passwordBody = password.toRequestBody("text/plain".toMediaTypeOrNull())

        val avatarPart = MultipartBody.Part.createFormData(
            "avatar",
            avatarFile.name,
            avatarFile.asRequestBody("image/*".toMediaTypeOrNull())
        )

        val coverPart = coverImageFile?.let {
            MultipartBody.Part.createFormData(
                "coverImage",
                it.name,
                it.asRequestBody("image/*".toMediaTypeOrNull())
            )
        }

        val call = api.registerUser(usernameBody, emailBody, passwordBody, avatarPart, coverPart)
        call.enqueue(object : Callback<ApiResponse> {
            override fun onResponse(
                call: Call<ApiResponse>,
                response: Response<ApiResponse>
            ) {
                if (response.isSuccessful && response.body() != null) {
                    onSuccess(response.body()!!)
                } else {
                    onError("Registration failed with code ${response.code()}")
                }
            }

            override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                onError(t.message ?: "Unknown error occurred")
            }
        })
    }
}
