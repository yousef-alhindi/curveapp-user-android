package com.fluper.curve_user_android.request

data class PackageRateOrdersRequest(
    val orderId: String,
    val ratings: List<Rating>,
    val userId: String
) {
    data class Rating(
        val restId: String?="",
        val star: Int?=0,
        val review: String?="")
}