package com.fluper.curve_user_android.response

data class AddToCartResponse(
    val message: String?,
    var success: Boolean?,
    val `data`: Data?=null,

    ) {
    data class Data(
        val _id: String?,
        val amount: Int?,
        val createdAt: String?,
        val items: List<Item>?=null,
        val restId: String?,
        val status: Int?,
        val updatedAt: String?,
        val userId: String?
    ) {
        data class Item(
            val customize: List<String>?,
            val itemId: String?,
            val quantity: Int?)
    }
}