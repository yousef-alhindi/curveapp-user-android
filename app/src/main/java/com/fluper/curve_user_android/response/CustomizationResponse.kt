package com.fluper.curve_user_android.response

data class CustomizationResponse(
    val message: String?,
    val success: Boolean?,
    val `data`: Data?=null,

    ) {
    data class Data(
        val _id: String?,
        val createdAt: Long?,
        val customizeItems: List<CustomizeItem>?=null,
        val description: String?,
        val image: String?,
        val isDeleted: Boolean?,
        val itemType: Int?,
        val name: String?,
        val nutrition: Nutrition?=null,
        val price: Int?,
        val resCategoryId: String?,
        val restId: String?,
        val status: Boolean?,
        val updatedAt: Long?
    ) {
        data class CustomizeItem(
            val _id: String?,
            val createdAt: Long?,
            val isDeleted: Boolean?,
            val menuId: String?,
            val name: String?,
            val price: Int?,
            val status: Boolean?,
            val updatedAt: Long?
        )

        data class Nutrition(
            val calories: Int?,
            val carbs: Int?,
            val fat: Int?,
            val protein: Int?
        )
    }
}