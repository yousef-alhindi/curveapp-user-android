package com.fluper.curve_user_android.request

data class AdminPackageAddToCartRequest(
    val add: Boolean,
    val packageId: String,
    val restId: String
)