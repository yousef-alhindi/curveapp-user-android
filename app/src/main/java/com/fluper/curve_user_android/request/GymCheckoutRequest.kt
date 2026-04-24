package com.fluper.curve_user_android.request

data class GymCheckoutRequest(
    val amountPaid: String,
    val discount: String,
    val gymCartId: String,
    val paymentId: String,
    val paymentMethod: Int,
    val promoCodeId: String?=null,
    val startDate: String
)