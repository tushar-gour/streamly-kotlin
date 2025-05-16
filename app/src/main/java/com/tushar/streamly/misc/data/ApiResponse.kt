package com.tushar.streamly.misc.data

data class ApiResponse(
    val status: Int,
    val message: String,
    val data: UserData
)
