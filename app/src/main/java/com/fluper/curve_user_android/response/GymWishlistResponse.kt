package com.fluper.curve_user_android.response

data class GymWishlistResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val createdAt: String,
        val gymId: GymId,
        val isWishlist: Boolean,
        val updatedAt: String,
        val userId: String,
        val distanceInKm:Double?
    ) {
        data class GymId(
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
            val deviceToken: String,
            val deviceType: Int,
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
            val location: Location,
            val mobileNumber: String,
            val name: String,
            val otp: Int,
            val ownerName: String,
            val profileCompletion: Int,
            val profileImage: String,
//            val rejected_reason: RejectedReason,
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
        }
    }
}