package com.fluper.curve_user_android.response

data class GymPackagesDetailResponse(
    var `data`: Data?=null,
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
        val deviceToken: String,
        val deviceType: Int,
        val distance: Double,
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
        val `package`: String,
        val packages: List<Package>,
        val profileCompletion: Int,
        val profileImage: String,
//        val rejected_reason: String,
        val reviews: List<Any>,
        val updatedAt: Long,
        var isWishlist:Boolean=false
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
            val idProof: String,
            val license: String
        )

        data class Location(
            val coordinates: List<Double>,
            val type: String
        )

        data class Package(
            val _id: String,
            val createdAt: Long,
            val description: String,
            val durations: List<Duration>,
            val gender: String,
            val gymId: String,
            val image: String,
            val isBlocked: Boolean,
            val isDeleted: Boolean,
            val name: String,
            val termAndCond: String,
            val updatedAt: Long,
            var selected:Int?,
            ) {
            data class Duration(
                val _id: String,
                val duration: Int,
                val price: Int
            )
        }
    }
}