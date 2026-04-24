package com.fluper.curve_user_android.response

data class SupplementAddToCartResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val amount: Int,
        val bundles: List<Bundle>?=null,
        val createdAt: Long,
        val deliveryOption: Int,
        val isDeleted: Boolean,
        val items: List<Item>,
        val status: Int,
        val supplementSeller: String,
        val updatedAt: Long,
        val userId: String
    ) {
        data class Bundle(
            val _id: String?,
            val amount: Int?,
            val bundleId: String?,
            val quantity: Int?
        )

        data class Item(
            val _id: String,
            val amount: Int,
            val itemId: String,
            val quantity: Int,
            val stockId: String
        )
    }
}