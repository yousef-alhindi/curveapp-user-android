package com.fluper.curve_user_android.response

data class ResponseGetCarts(
    val `data`: Data?,
    val message: String?,
    val success: Boolean?
) {
    data class Data(
        val _id: String?,
        val restId: String?,
        val restName: String?,
        val totalAmount: Int?,
        val totalItems: Int?
    )
}