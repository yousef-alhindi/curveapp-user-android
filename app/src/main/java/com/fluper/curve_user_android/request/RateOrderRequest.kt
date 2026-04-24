package com.fluper.curve_user_android.request

data class RateOrderRequest(
    val items: List<Item>,
    val orderId: String,
    val restId: String,
    val review: String,
    val star: Int,
    val userId: String,
    val deliveryBoyRating:Int,
    val driverReview:String,
    val driverId:String
) {
    data class Item(
        val _id: String,
        val rating: String
    )
}

data class SupplementRateOrderRequest(
    val itemRatings: List<ItemRating>,
    val orderId: String,
    val deliveryRating: Int,
    val deliveryReview: String,
    val sellerRating: Int,
    val sellerReview: String
) {
    data class ItemRating(
        val itemId: String,
        val rating: Int,
        val review: String
    )
}