package com.fluper.curve_user_android.request

data class GymAddToCartRequest(
    val duration: Int,
    val gymId: String,
    val packageId: String
)