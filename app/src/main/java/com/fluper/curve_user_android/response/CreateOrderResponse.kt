package com.fluper.curve_user_android.response

data class CreateOrderResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val addressId: String?,
        val anySuggestion: String?,
        val deliveryAmount: Int?,
        val orderType: String?,
        val paymentId: String?,
        val paymentMethod: String?,
        val restaurentCartId: String?,
        val scheduledDate: String?,
        val status: Int?,
        val totalAmount: Int?,
        val userId: String?
    )
}