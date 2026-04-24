package com.fluper.curve_user_android.ui.m5

data class RestaurantPackageByCategoryResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val categoryName: String,
        val createdAt: Long,
        val description: String,
        val isDeleted: Boolean,
        val joinFee: Int,
        val joiningFeeType: Int,
        val logicType: Int,
        val position: Int,
        val restaurants: List<Restaurant>,
        val sectionType: Int,
        val service: String,
        val status: Int,
        val updatedAt: Long
    ) {
        data class Restaurant(
            val SignUpByEmail: Boolean,
            val SignUpByPhone: Boolean,
            val _id: String,
            val accessToken: String,
            val active: Boolean,
            val addressDetails: AddressDetails,
            val bankDetails: BankDetails,
            val colorCode: String,
            val countryCode: String,
            val createdAt: Long,
            val deliveryAmount: Int,
            val deliveryEstimatedTime: String,
            val deviceToken: String,
            val deviceType: Int,
            val distance: Double,
            val distanceInKm: Double,
            val documents: Documents,
            val email: String,
            val freeDeliveryAmount: Int,
            val isBankDetailsUpdated: Boolean,
            val isBlocked: Boolean,
            val isDeleted: Boolean,
            val isDelivery: Boolean,
            val isDocumentsUploaded: Boolean,
            val isLocationDetails: Boolean,
            val isOtpVerified: Boolean,
            val isPickUp: Boolean,
            val isWishlist: Boolean,
            val location: Location,
            val mobileNumber: String,
            val offerRef: OfferRef,
            val otp: Int,
            val ownerName: String,
            val profileCompletion: Int,
            val profileImage: String,
            val profileType: Int,
            val rejected_reason: String,
            val resCategory: List<ResCategory>,
            val resName: String,
            val restaurantStatus: Int,
            val updatedAt: Long
        ) {
            data class AddressDetails(
                val address: String,
                val building: String,
                val postalCode: String,
                val resLogo: String,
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
                val workingDays: List<String>
            )

            data class Location(
                val coordinates: List<Double>,
                val type: String
            )

            class OfferRef

            data class ResCategory(
                val _id: String,
                val createdAt: Long,
                val cuisineName: String,
                val isDeleted: Boolean,
                val updatedAt: Long
            )
        }
    }
}