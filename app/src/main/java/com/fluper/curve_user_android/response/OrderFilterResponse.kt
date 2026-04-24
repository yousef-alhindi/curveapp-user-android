package com.fluper.curve_user_android.response

data class OrderFilterResponse(
    val orders: List<Order>?=null
) {
    data class Order(
        val __v: Int,
        val _id: String,
        val addressId: String,
        val anySuggestion: String,
        val cancellationDate: String,
        val cancellationReason: String,
        val createdAt: Long,
        val deliveryAmount: Int,
        val discountedAmount: Int,
        val isDeleted: Boolean,
        val orderId: Int,
        val orderType: Int,
        val paymentId: String,
        val paymentMethod: Int,
        val promoCodeId: String,
        val promocodeDetail: PromocodeDetail,
        val promocodeId: String,
        val restaurentCartId: String,
        val scheduledDate: String,
        val status: Int,
        val totalAmount: Int,
        val totalItemAmount: Int,
        val updatedAt: Long,
        val userId: String
    ) {
        data class PromocodeDetail(
            val discount: Int,
            val name: String,
            val promocode: String
        )
    }
}