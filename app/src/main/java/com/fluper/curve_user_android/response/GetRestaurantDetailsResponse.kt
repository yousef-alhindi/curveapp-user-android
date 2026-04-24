package com.fluper.curve_user_android.response

data class GetRestaurantDetailsResponse(
    val message: String?,
    val success: Boolean?,
    val `data`: Data?=null,
    ) {
    data class Data(
        val SignUpByEmail: Boolean?,
        val SignUpByPhone: Boolean?,
        val _id: String?,
        val accessToken: String?,
        val addressDetails: AddressDetails?=null,
        val bankDetails: BankDetails?=null,
        val colorCode: String?,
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
        var isWishlist: Boolean?,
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
        val freeDeliveryAmount:Int?,
        val deliveryAmount:Int?,
        val deliveryEstimatedTime:String?,
        val active:Boolean?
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
            val workingDays: List<String>?
        )

        data class Location(
            val coordinates: List<Double>,
            val type: String?
        )

        data class ResCategory(
            val _id: String?,
            val createdAt: Long?,
            val cuisineName: String?,
            val isDeleted: Boolean?,
            val updatedAt: Long?
        )
    }
}