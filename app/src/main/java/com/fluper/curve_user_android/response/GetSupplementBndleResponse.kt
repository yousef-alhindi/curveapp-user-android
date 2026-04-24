package com.fluper.curve_user_android.response

data class GetSupplementBndleResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val createdAt: Long,
        val description: String,
        val gender: String,
        val image: String,
        val isBlocked: Boolean,
        val isDeleted: Boolean,
        val name: String,
        val price: Int,
        val products: List<Product>,
        val quantity: Int,
        val supplementSeller: String,
        val type: String,
        val updatedAt: Long,
        val bundleCartId:String?
    ) {
        data class Product(
            val _id: String,
            val stockId: String
        )
    }
}