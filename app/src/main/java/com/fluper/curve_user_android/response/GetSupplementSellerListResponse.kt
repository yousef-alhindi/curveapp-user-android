package com.fluper.curve_user_android.response

data class GetSupplementSellerListResponse(
    var `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val banners: List<Banner>?=null,
        val categoryName: String,
        val description: String,
        val position: Int,
        val status: Int,
        val supplementSellers: List<SupplementSeller>?= arrayListOf()
    ) {
        data class Banner(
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

        data class SupplementSeller(
            val _id: String,
            val active: Boolean,
            val addressDetails: AddressDetails,
            val colorCode: String,
            val deliveryAmount: Int,
            val deliveryEstimatedTime: String,
            val distance: Double,
            val distanceInKm: Double,
            val documents: Documents,
            val email: String,
            val freeDeliveryAmount: Int,
            val isDelivery: Boolean,
            val isPickUp: Boolean,
            val location: Location,
            val name: String,
            val ownerName: String,
            val supplementStatus: Int,
            var isWishlist:Boolean
        ) {
            data class AddressDetails(
                val address: String,
                val building: String,
                val postalCode: String,
                val street: String,
                val supLogo: String
            )

            data class Documents(
                val closingTime: String,
                val idProof: String,
                val license: String,
                val openingTime: String,
                val workingDays: List<Any>
            )

            data class Location(
                val coordinates: List<Double>,
                val type: String
            )
        }
    }
}