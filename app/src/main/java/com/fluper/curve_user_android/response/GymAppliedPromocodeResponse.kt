package com.fluper.curve_user_android.response

data class GymAppliedPromocodeResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val amountToPay: Int,
        val discount: Int,
        val itemTotal: Int
    )
}