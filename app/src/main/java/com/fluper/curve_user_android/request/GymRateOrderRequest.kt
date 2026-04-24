package com.fluper.curve_user_android.request

data class GymRateOrderRequest(
    val rating: Int,
    val review: String,
    val subscriptionId: String
)