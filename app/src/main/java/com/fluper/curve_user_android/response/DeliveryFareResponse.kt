package com.fluper.curve_user_android.response

data class DeliveryFareResponse(
    val `data`: Data?=null,
    val message: String,
    val status: Boolean
) {
    data class Data(
        val deliveryAmount: Int,
        val estimatedDeliveryTimeInMintutes: Int
    )
}