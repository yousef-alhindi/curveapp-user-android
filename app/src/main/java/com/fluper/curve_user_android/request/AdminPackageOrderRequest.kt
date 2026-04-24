package com.fluper.curve_user_android.request


data class AdminPackageOrderRequest(
    val addressId: String,
    val cartId: String,
    val duration: Int,
    val packageType: Int,
    val paymentId: String,
    val paymentMethod: Int,
    val restaurants: List<RestaurantDetails>,
    val userId: String
) {
    data class RestaurantDetails(
        val time: Long,
        val startDate: Long,
        val _id: String,
        val anySuggestion:String

    )
}