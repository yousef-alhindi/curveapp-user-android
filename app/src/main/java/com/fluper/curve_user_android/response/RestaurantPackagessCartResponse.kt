package com.fluper.curve_user_android.response

import com.fluper.curve_user_android.response.GetSingleRestCartResponse.Data


data class RestaurantMultiplePackagessCartResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val adminPackageId: String,
        val amount: Int,
        val createdAt: Long,
        val packageId: String,
        val packageName: String,
        val restaurant: Restaurant,
        val status: Int,
        val updatedAt: Long,
        val userId: String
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