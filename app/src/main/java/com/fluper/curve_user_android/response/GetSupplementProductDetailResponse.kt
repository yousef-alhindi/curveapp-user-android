package com.fluper.curve_user_android.response

data class GetSupplementProductDetailResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val averageRating: String,
        val brandName: String,
        val createdAt: Long,
        val description: String,
        val images: List<String>,
        val isBlocked: Boolean,
        val isDeleted: Boolean,
        val name: String,
        val quantity: Int,
        val reviews: List<Review>?=null,
        val stock: List<Stock>,
        val supplementSeller: String,
        val type: String,
        val updatedAt: Long) {
        data class Review(
            val _id: String,
            val createdAt: Long,
            val rating: Int?,
            val review: String,
            val userId: UserId) {

            data class UserId(
                val _id: String,
                val fullName: String,
                val profileImage: String)
        }

        data class Stock(
            val _id: String,
            val addedQuantity: Int,
            val isActive: Boolean,
            val mrp: Int,
            val quantity: Int,
            val sellingPrice: Int,
            val size: Int
        )
    }
}