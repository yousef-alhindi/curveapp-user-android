package com.fluper.curve_user_android.request

data class CreateOrderRequest(
    val addressId: String?,
    val anySuggestion: String?,
    val orderType: Int?,
    val paymentId: String?,
    val paymentMethod: Int?,
    val promoCodeId: String?,
    val restaurentCartId: String?,
    val scheduledDate: String?,
    val userId: String?
)

data class CreateOrderSupplementsRequest(
    val addressId: String?,
    val anySuggestion: String?,
    val paymentId: String?,
    val paymentMethod: Int?,
    val promoCodeId: String?,
    val supCartId: String?,
    val deliveryOption: String?,
    val userId: String?
)