package com.fluper.curve_user_android.request

data class PackageOrderPlacedRequest(
    val addressId: String,
    val duration: Int,
    val packageType: Int,
    val paymentId: String,
    val paymentMethod: Int,
    val promoCodeId: String,
    val restaurentCartId: String,
    val startDate: Long,
    val time: Long,
    val userId: String,
    val anySuggestion:String?=null
)