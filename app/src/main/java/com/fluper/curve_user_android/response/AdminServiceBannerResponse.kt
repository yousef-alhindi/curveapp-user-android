package com.fluper.curve_user_android.response

data class AdminServiceBannerResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val bannerType: Int,
        val colorCode: String,
        val createdAt: Long,
        val image: String,
        val isDeleted: Boolean,
        val name: String,
        val offerRef: OfferRef,
        val service: String,
        val updatedAt: Long
    ) {
        data class OfferRef(
            val _id: String,
            val bogoValues: BogoValues,
            val createdAt: Long,
            val discountType: Int,
            val discountUpto: Int,
            val eligibityCriteria: Int,
            val endDate: String,
            val flatDiscountValue: Int,
            val isDeleted: Boolean,
            val isPromoCodeRequired: Boolean,
            val joinFee: Int,
            val joiningFeeType: Int,
            val minimumOrderValue: Int,
            val name: String,
            val percentDiscountValue: Int,
            val promoCode: String,
            val service: String,
            val startDate: String,
            val status: Boolean,
            val termAndCondition: String,
            val updatedAt: Long
        ) {
            data class BogoValues(
                val buy: Int,
                val `get`: Int
            )
        }
    }
}