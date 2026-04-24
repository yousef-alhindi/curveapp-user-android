package com.fluper.curve_user_android.response

data class GetSupplementRemoveDataResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val _id: String,
        val brandName: String,
        val createdAt: Long,
        val description: String,
        val images: List<String>,
        val isBlocked: Boolean,
        val isDeleted: Boolean,
        val name: String,
        val quantity: Int,
        val stock: List<Stock>,
        val supplementSeller: String,
        val type: String,
        val updatedAt: Long
    ) {
        data class Stock(
            val _id: String,
            val addedQuantity: Int,
            val isActive: Boolean,
            val mrp: Int,
            val quantity: Int,
            val sellingPrice: Int,
            val size: Int,
            val cartStockId:String
        )
    }
}