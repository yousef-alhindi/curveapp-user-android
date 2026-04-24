package com.fluper.curve_user_android.response

data class AdminPackMenuResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val createdAt: Long,
        val description: String,
        val duration: Int,
        val goal: Int,
        val image: String,
        val isDeleted: Boolean,
        val name: String,
        val packageId: String,
        val price: Int,
        val restaurants: Restaurants,
        val status: Boolean,
        val termAndCondition: String,
        val upTo: Int,
        val updatedAt: Long
    ) {
        data class Restaurants(
            val _id: String,
            val categories: List<Category>,
            val status: Boolean
        ) {
            data class Category(
                val _id: String,
                val category: String,
                val substituteItems: List<SubstituteItem>,
                val totalItems: List<TotalItem>
            ) {
                data class SubstituteItem(
                    val _id: String,
                    val calories: String,
                    val carbs: String,
                    val description: String,
                    val fat: String,
                    val image: String,
                    val itemName: String,
                    val price: Int,
                    val protein: String,
                    val type: Int
                )

                data class TotalItem(
                    val _id: String,
                    val calories: String,
                    val carbs: String,
                    val description: String,
                    val fat: String,
                    val image: String,
                    val itemName: String,
                    val price: Int,
                    val protein: String,
                    val type: Int
                )
            }
        }
    }
}