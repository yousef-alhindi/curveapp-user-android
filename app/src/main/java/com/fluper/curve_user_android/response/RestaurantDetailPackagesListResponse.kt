package com.fluper.curve_user_android.response

data class RestaurantDetailPackagesListResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val categories: List<Category>,
        val createdAt: Long,
        val description: String,
        val durations: List<Duration>,
        val goal: Int,
        var selected:Int?,
        val image: String,
        val isDeleted: Boolean,
        val name: String,
        val packageId: String,
        val restId: String,
        val status: Boolean,
        val termsAndCondition: String,
        val updatedAt: Long,
        val active:Boolean?=true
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

        data class Duration(
            val _id: String,
            val duration: Int,
            val packagePrice: Int
        )
    }
}