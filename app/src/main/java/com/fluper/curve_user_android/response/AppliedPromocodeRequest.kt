package com.fluper.curve_user_android.response

data class AppliedPromocodeRequest(
    val promoCodeId: String,
    val restId: String,
    val totalAmount: Int
)

data class AppliedPromocodeSupplementsRequest(
    val promoCodeId: String,
    val supSellerId: String,
    val totalAmount: Int
)
