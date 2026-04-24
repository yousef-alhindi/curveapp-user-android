package com.fluper.curve_user_android.response

data class AllRestaurantResponse(
    val `data`: List<Data>?=null,
    val message: String?,
    val success: Boolean?
) {
    data class Data(
        val _id: String?,
        val accessToken: String?,
        val addressDetails: AddressDetails?=null,
        val bankDetails: BankDetails?=null,
        val colorCode: String="",
        val countryCode: String?,
        val createdAt: Long?,
        val deviceToken: String?,
        val deviceType: Int?,
        val documents: Documents?=null,
        val email: String?,
        val isBankDetailsUpdated: Boolean?,
        val isBlocked: Boolean?,
        val isDelivery: Boolean?,
        val isDocumentsUploaded: Boolean?,
        val isLocationDetails: Boolean?,
        val isOtpVerified: Boolean?,
        val isPickUp: Boolean?,
        val location: Location?=null,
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
        val isWishlist: Boolean?=null,
        val deliveryAmount:Int?=null,
        val updatedAt: Long?,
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
            val updatedAt: Long?,
            val cuisineName:String
        )
    }
}