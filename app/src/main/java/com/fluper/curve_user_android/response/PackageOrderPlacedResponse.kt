package com.fluper.curve_user_android.response

data class PackageOrderPlacedResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val addressId: String,
        val anySuggestion: String,
        val cancellationDate: Any,
        val cancellationReason: String,
        val createdAt: Long,
        val dates: List<Date>,
        val deliveryAmount: Int,
        val discountedAmount: Int,
        val expired: Boolean,
        val isDeleted: Boolean,
        val orderId: String,
        val packageDetails: PackageDetails,
        val packageType: Int,
        val paymentId: String,
        val paymentMethod: Int,
        val promoCodeId: String,
        val restaurentCartId: String,
        val startDate: Long,
        val status: Int,
        val time: Int,
        val totalAmount: Int,
        val updatedAt: Long,
        val userId: String
    ) {
        data class Date(
            val date: Long,
            val status: Int
        )

        data class PackageDetails(
            val categories: List<Category>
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