package com.fluper.curve_user_android.response

data class GymHomePageResponse(
    var `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val banners: List<Banner>?=null,
        val categoryName: String,
        val createdAt: Long,
        val description: String,
        val gyms: List<Gym>,
        val isDeleted: Boolean,
        val joinFee: Int,
        val joiningFeeType: Int,
        val logicType: Int,
        val position: Int,
        val sectionType: Int,
        val service: String,
        val status: Int,
        val updatedAt: Long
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

        data class Gym(
            val SignUpByEmail: Boolean,
            val SignUpByPhone: Boolean,
            val _id: String,
            val accessToken: String,
            val active: Boolean,
            val addressDetails: AddressDetails,
            val avgRating: Any,
            val bankDetails: BankDetails,
            val colorCode: String,
            val countryCode: String,
            val createdAt: Long,
            val deviceToken: String,
            val deviceType: Int,
            val distance: Double,
            val distanceInKm: Double,
            val documents: Documents,
            val email: String,
            val gymStatus: Int,
            val gymType: String,
            val isBankDetailsUpdated: Boolean,
            val isBlocked: Boolean,
            val isDeleted: Boolean,
            val isDelivery: Boolean,
            val isDocumentsUploaded: Boolean,
            val isLocationDetails: Boolean,
            val isOtpVerified: Boolean,
            val isPickUp: Boolean,
            var isWishlist: Boolean,
            val location: Location,
            val mobileNumber: String,
            val name: String,
            val otp: Int,
            val ownerName: String,
            val profileCompletion: Int,
            val profileImage: String,
            val ratings: List<Any>,
//            val rejected_reason: RejectedReason,
            val saved: List<Saved>,
            val updatedAt: Long
        ) {
            data class AddressDetails(
                val address: String,
                val building: String,
                val gymLogo: String,
                val postalCode: String,
                val street: String
            )

            data class BankDetails(
                val accHolderName: String,
                val bankAccountNo: String,
                val bankCode: String,
                val bankName: String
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

            data class RejectedReason(
                val reason: String,
                val rejectedBy: String
            )

            data class Saved(
                val _id: String,
                val createdAt: String,
                val gymId: String,
                val updatedAt: String,
                val userId: String
            )
        }
    }
}