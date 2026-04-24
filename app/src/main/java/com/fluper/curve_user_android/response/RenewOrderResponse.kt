package com.fluper.curve_user_android.response

data class RenewOrderResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val amount: Int,
        val createdAt: Long,
        val duration: Int,
        val isDeleted: Boolean,
        val restaurants: List<Restaurant>?=null,
        val packageId: String,
        val restId: String,
        val status: Int,
        val updatedAt: Long,
        val totalAmount: Int?=null,
        val userId: String
    )

    data class Restaurant(
        val _id: String,
        val amount: Int
    )
}