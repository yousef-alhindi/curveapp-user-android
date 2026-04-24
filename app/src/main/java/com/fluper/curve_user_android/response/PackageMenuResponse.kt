package com.fluper.curve_user_android.response

data class PackageMenuResponse(
    val `data`: Data?=null,
    val message: String,
    var status: Boolean
) {
    data class Data(
        val packageDetails: PackageDetails?=null
    ) {
        data class PackageDetails(
            val categories: List<Category>?=null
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