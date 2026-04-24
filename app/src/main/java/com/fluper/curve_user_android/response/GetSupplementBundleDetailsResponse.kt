package com.fluper.curve_user_android.response

data class GetSupplementBundleDetailsResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val description: String,
        val image: String,
        val isBlocked: Boolean,
        val isDeleted: Boolean,
        val name: String,
        val price: Int,
        val products: List<Product>?=null,
        val quantity:Int
    ) {
        data class Product(
            val _id: String,
            val `data`: Data,
            val stockId: String
        ) {
            data class Data(
                val brandName: String,
                val description: String,
                val images: List<String>,
                val isBlocked: Boolean,
                val isDeleted: Boolean,
                val name: String,
                val stock: Stock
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
    }
}