package com.fluper.curve_user_android.response

data class AdminPackagesListResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val createdAt: Long,
        val description: String,
        val duration: Int,
        val goal: Int,
        val image: String,
        val isDeleted: Boolean,
        val name: String,
        val packageId: String,
        val price: Int,
        val restaurants: List<Restaurant>,
        val status: Boolean,
        val termAndCondition: String,
        val totalRestaurants: Int,
        val upTo: Int,
        val updatedAt: Long
    ) {
        data class Restaurant(
            val _id: Id,
            val categories: List<Any>,
            val status: Boolean
        ) {
            data class Id(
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
                val otp: Int,
                val ownerName: String,
                val profileCompletion: Int,
                val profileImage: String,
                val profileType: Int,
                val rejected_reason: String,
                val resCategory: List<String>,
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
            }
        }
    }
}