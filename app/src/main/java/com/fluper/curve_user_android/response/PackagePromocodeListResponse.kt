package com.fluper.curve_user_android.response

data class PackagePromocodeListResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val offerDetails: OfferDetails
    ) {
        data class OfferDetails(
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