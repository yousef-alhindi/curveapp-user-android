package com.fluper.curve_user_android.response

data class YouMustTryResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val createdAt: Long,
        val customizeMenu: List<Any>,
        val description: String,
        val image: String,
        val isDeleted: Boolean,
        val itemId: String,
        val itemType: Int,
        val name: String,
        val nutrition: Nutrition,
        val price: Int,
        val quantity: Int,
        val resCategoryId: String,
        val restId: String,
        val status: Boolean,
        val updatedAt: Long
    ) {
        data class Nutrition(
            val calories: Int,
            val carbs: Int,
            val fat: Int,
            val protein: Int
        )
    }
}