package com.fluper.curve_user_android.response

data class PackageRateOrdersResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val _id: String,
        val createdAt: Long,
        val isDeleted: Boolean,
        val orderId: String,
        val restId: String,
        val review: String,
        val star: Int,
        val status: Boolean,
        val updatedAt: Long,
        val userId: String
    )
}