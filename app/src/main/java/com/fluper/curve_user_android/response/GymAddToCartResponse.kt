package com.fluper.curve_user_android.response

data class GymAddToCartResponse(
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
        val gymId: String,
        val isDeleted: Boolean,
//        val packageId: String,
        val status: Int,
        val updatedAt: Long,
        val userId: String
    )
}