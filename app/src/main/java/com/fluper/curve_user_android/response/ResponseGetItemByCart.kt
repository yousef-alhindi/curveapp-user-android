package com.fluper.curve_user_android.response

data class ResponseGetItemByCart(
    var `data`: ArrayList<Data>?,
    val message: String?,
    val success: Boolean?
) {
    data class Data(
        val _id: String?,
        val instructions: String?,
        val amount: Int?,
        val customize: List<String>?,
        val customizeDetails: List<ResponseGetCart.Data.Item.CustomizeDetail>?,
        val itemDetails: ItemDetails?,
        val itemId: String?,
        val quantity: Int?
    ) {
        data class ItemDetails(
            val _id: String?,
            val createdAt: Long?,
            val description: String?,
            val image: String?,
            val isDeleted: Boolean?,
            val itemType: Int?,
            val name: String?,
            val nutrition: Nutrition?,
            val price: Int?,
            val resCategoryId: String?,
            val restId: String?,
            val status: Boolean?,
            val updatedAt: Long?
        ) {
            data class Nutrition(
                val calories: Int?,
                val carbs: Int?,
                val fat: Int?,
                val protein: Int?
            )
        }
    }
}