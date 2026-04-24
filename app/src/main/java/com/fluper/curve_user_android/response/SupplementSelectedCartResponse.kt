package com.fluper.curve_user_android.response

data class SupplementSelectedCartResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val supplementSellerId: String,
        val totalAmount: Int,
        val totalItems: Int
    )
}