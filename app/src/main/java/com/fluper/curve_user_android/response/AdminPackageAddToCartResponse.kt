package com.fluper.curve_user_android.response

data class AdminPackageAddToCartResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val createdAt: Long,
        val isDeleted: Boolean,
        val packageId: String,
        val restaurants: List<Restaurant>,
        val status: Int,
        val totalAmount: Int,
        val updatedAt: Long,
        val userId: String
    ) {
        data class Restaurant(
            val _id: String,
            val amount: Int,
            val startDate: Long
        )
    }
}