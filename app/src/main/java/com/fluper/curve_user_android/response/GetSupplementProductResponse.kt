package com.fluper.curve_user_android.response

data class  GetSupplementProductResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val brandName: String,
        val createdAt: Long,
        val description: String,
        val images: List<String>?=null,
        val isBlocked: Boolean,
        val isDeleted: Boolean,
        val name: String,
        val stock: List<Stock>?=null,
        val supplementSeller: String,
        val type: String,
        val updatedAt: Long,
        val quantity:Int?=0
    ) {
        data class Stock(
            val _id: String,
            val isActive: Boolean,
            val mrp: Int,
            val quantity: Int,
            val sellingPrice: Int,
            val size: Int
        )
    }
}