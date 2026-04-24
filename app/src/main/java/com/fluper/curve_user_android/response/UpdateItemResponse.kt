package com.fluper.curve_user_android.response

data class UpdateItemResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val amount: Int,
        val createdAt: Long,
        val deliveryOption: Int,
        val isDeleted: Boolean,
        val items: List<Item>?=null,
        val restId: String,
        val status: Int,
        val updatedAt: Long,
        val userId: String
    ) {
        data class Item(
            val _id: String,
            val amount: Int,
            val customize: List<String>,
            val instructions: String,
            val isCustomize: Boolean,
            val itemId: String,
            val quantity: Int
        )
    }
}