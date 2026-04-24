package com.fluper.curve_user_android.response

data class GymPromocodelistResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val bannerType: Int,
        val bogoValues: BogoValues,
        val createdAt: Long,
        val discountType: Int,
        val discountUpto: Int,
        val eligibityCriteria: Int,
        val endDate: String,
        val flatDiscountValue: Int,
        val isActive: Boolean,
        val isPurchasedBysubscription: Boolean,
        val joinFee: Int,
        val name: String,
        val packageExpired: Long,
        val percentDiscountValue: Int,
        val promoCode: String,
        val service: String,
        val startDate: String,
        val termAndCondition: String,
        val updatedAt: Long
    ) {
        data class BogoValues(
            val buy: Int,
            val `get`: Int
        )
    }
}