package com.fluper.curve_user_android.response

data class GetCartScreenResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val amount: Int,
        val createdAt: Long,
        val duration: Int,
        val gymId: GymId,
        val isDeleted: Boolean,
        val packageId: PackageId,
        val status: Int,
        val updatedAt: Long,
        val userId: String,
        val distanceInKm:String?

    ) {
        data class GymId(
            val SignUpByEmail: Boolean,
            val SignUpByPhone: Boolean,
            val _id: String,
            val active: Boolean,
            val distance:String?,
            val addressDetails: AddressDetails,
//            val averageRating: Int,
            val colorCode: String,
            val countryCode: String,
            val createdAt: Long,
            val deviceToken: String,
            val deviceType: Int,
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
            val ownerName: String,
            val profileCompletion: Int,
            val profileImage: String,
            val reviews: List<Any>,
            val updatedAt: Long
        ) {
            data class AddressDetails(
                val address: String,
                val building: String,
                val gymLogo: String,
                val postalCode: String,
                val street: String
            )

            data class Location(
                val coordinates: List<Double>,
                val type: String
            )
        }

        data class PackageId(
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
        ) {
            data class Duration(
                val _id: String,
                val duration: Int,
                val price: Int
            )
        }
    }
}