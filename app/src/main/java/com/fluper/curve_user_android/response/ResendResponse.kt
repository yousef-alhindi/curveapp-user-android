package com.fluper.curve_user_android.response

data class ResendResponse(
    val data: ResendData?,
    val message: String,
    val success: Boolean
)

data class ResendData(
    val accessToken: String
)