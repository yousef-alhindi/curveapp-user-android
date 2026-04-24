package com.fluper.curve_user_android.response

data class SupplementBannerOfferResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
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
        var isWishlist: Boolean,
        val location: Location,
        val mobileNumber: String,
        val name: String,
        val otp: Int,
        val ownerName: String,
        val profileCompletion: Int,
        val profileImage: String,
//        val rejected_reason: String,
        val supplementStatus: Int,
        val updatedAt: Long
    ) {
        data class AddressDetails(
            val address: String,
            val building: String,
            val postalCode: String,
            val street: String,
            val supLogo: String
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
    }
}