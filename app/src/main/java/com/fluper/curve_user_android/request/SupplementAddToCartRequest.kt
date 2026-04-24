package com.fluper.curve_user_android.request

data class SupplementAddToCartRequest(
    val deliveryOption: Int,
    val itemId: String,
    val quantity: Int,
    val stockId: String,
    val type: Int,
    val bundleId:String?=null,
    val cartType:String

)