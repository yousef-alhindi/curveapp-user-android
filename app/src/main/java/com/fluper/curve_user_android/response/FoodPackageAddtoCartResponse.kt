package com.fluper.curve_user_android.response

data class FoodPackageAddtoCartResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val adminPackageId: String,
        val amount: Int,
        val createdAt: Long,
        val duration: Int,
        val isDeleted: Boolean,
        val restId: String,
        val startDate: Long,
        val status: Int,
        val updatedAt: Long,
        val userId: String
    )
}