package com.fluper.curve_user_android.response

data class GymBannerOfferResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val SignUpByEmail: Boolean,
        val SignUpByPhone: Boolean,
        val _id: String,
        var isWishlist:Boolean?=false,
        val accessToken: String,
        val active: Boolean,
        val addressDetails: AddressDetails,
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
        val hasOffer: Boolean,
        val isBankDetailsUpdated: Boolean,
        val isBlocked: Boolean,
        val isDeleted: Boolean,
        val isDelivery: Boolean,
        val isDocumentsUploaded: Boolean,
        val isLocationDetails: Boolean,
        val isOtpVerified: Boolean,
        val isPickUp: Boolean,
        val location: Location,
        val mobileNumber: String,
        val name: String,
        val offers: List<Offer>,
        val otp: Int,
        val ownerName: String,
        val profileCompletion: Int,
        val profileImage: String,
//        val rejected_reason: String,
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
            val bankNam:String,
            val bankName: String
        )

        data class Documents(
            val idProof: String,
            val license: String
        )

        data class Location(
            val coordinates: List<Double>,
            val type: String
        )

        data class Offer(
            val _id: String,
            val amount: Int,
            val bannerId: String,
            val createdAt: Long,
            val currency: String,
            val discountUpto: Int,
            val gymId: String,
            val isActive: Boolean,
            val isDeleted: Boolean,
            val isPurchasedBysubscription: Boolean,
            val offerId: String,
            val orderId: String,
            val packageExpired: Long,
            val paymentType: String,
            val status: Boolean,
            val transactionId: String,
            val updatedAt: Long
        )
    }
}