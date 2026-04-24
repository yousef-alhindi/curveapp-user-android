package com.fluper.curve_user_android.response

data class AdminOrderPlacedResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val addressId: String,
        val cancellationDate: Any,
        val cancellationReason: String,
        val cartId: String,
        val createdAt: Long,
        val deliveryAmount: Int,
        val isDeleted: Boolean,
        val orderId: String,
        val packageType: Int,
        val packagesExpired: Boolean,
        val paymentId: String,
        val paymentMethod: Int,
        val restaurants: List<Restaurant>,
        val status: Int,
        val totalAmount: Int,
        val updatedAt: Long,
        val userId: String
    ) {
        data class Restaurant(
            val _id: String,
            val dates: List<Date>,
            val expired: Boolean,
            val packageDetails: PackageDetails,
            val startDate: Long,
            val time: Int
        ) {
            data class Date(
                val date: Long,
                val status: Int
            )

            data class PackageDetails(
                val categories: List<Any>
            )
        }
    }
}