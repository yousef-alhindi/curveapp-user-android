package com.fluper.curve_user_android.ui.home.response.restaurant

data class HomePageRestaurantResponse(
    var `data`: List<Data>?=null,
    val message: String?,
    val success: Boolean?
) {
    data class Data(
        val _id: String?,
        val banners: List<Banner>?=null,
        val categoryName: String?,
        val createdAt: Long?,
        val description: String?,
        val joinFee: Int?,
        val joiningFeeType: Int?,
        val logicType: Int?,
        val position: Int?,
        val restaurants: List<Restaurant>?=null,
        val sectionType: Int?,
        val service: String?,
        val status: Int?,
        val updatedAt: Long?,
    ) {
        data class Banner(
            val _id: String?,
            val bannerType: Int?,
            val colorCode: String?,
            val createdAt: Long?,
            val image: String?,
            val name: String?,
            val offerRef: OfferRef?=null,
            val service: String?,
            val updatedAt: Long?
        ){
            data class OfferRef(
                val _id: String?,
                val bogoValues: BogoValues?,
                val createdAt: Long?,
                val discountType: Int?,
                val discountUpto: Int?,
                val eligibityCriteria: Int?,
                val endDate: String?,
                val flatDiscountValue: Int?,
                val isPromoCodeRequired: Boolean?,
                val joinFee: Int?,
                val joiningFeeType: Int?,
                val minimumOrderValue: Int?,
                val name: String?,
                val percentDiscountValue: Int?,
                val promoCode: String?,
                val service: String?,
                val startDate: String?,
                val status: Boolean?,
                val termAndCondition: String?,
                val updatedAt: Long?
            ) {
                data class BogoValues(
                    val buy: Int?,
                    val `get`: Int?
                )
            }
        }

        data class Restaurant(
            val _id: String?,
            val accessToken: String?,
            val addressDetails: AddressDetails?=null,
            val bankDetails: BankDetails?=null,
            val colorCode: String="",
            val countryCode: String?,
            val createdAt: Long?,
            val deviceToken: String?,
            val deviceType: Int?,
            val documents: Documents?,
            val email: String?,
            val isBankDetailsUpdated: Boolean?,
            val isBlocked: Boolean?,
            val isDelivery: Boolean?,
            val isDocumentsUploaded: Boolean?,
            val isLocationDetails: Boolean?,
            val isOtpVerified: Boolean?,
            val isPickUp: Boolean?,
            val location: Location?,
            val mobileNumber: String?,
            val otp: Int?,
            val ownerName: String?,
            val profileCompletion: Int?,
            val profileImage: String?,
            val profileType: Int?,
            val rejected_reason: String?,
            val resCategory: List<ResCategory>?=null,
            val resName: String?,
            val restaurantStatus: Int?,
            val updatedAt: Long?,
            var isWishlist: Boolean?=null,
            val deliveryAmount:Int?=null,
            val distanceInKm:String?

        ) {
            data class AddressDetails(
                val address: String?,
                val building: String?,
                val postalCode: String?,
                val resLogo: String?,
                val street: String?
            )

            data class BankDetails(
                val accHolderName: String?,
                val bankAccountNo: String?,
                val bankCode: String?,
                val bankName: String?
            )

            data class Documents(
                val closingTime: String?,
                val idProof: String?,
                val license: String?,
                val openingTime: String?,
                val workingDays: List<String>?=null
            )

            data class Location(
                val coordinates: List<Double>?=null,
                val type: String?
            )

            data class ResCategory(
                val _id: String?,
                val createdAt: Long?,
                val isDeleted: Boolean?,
                val resCategory: String?,
                val restId: String?,
                val status: Boolean?,
                val updatedAt: Long,
                val cuisineName:String
            )
        }
    }
}