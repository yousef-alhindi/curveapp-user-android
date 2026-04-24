package com.fluper.curve_user_android.ui.m6


import com.google.gson.annotations.SerializedName

data class GetRestaurantCartResponse(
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
        val isDeleted: Boolean,
        val packageId: PackageId,
        val restId: RestId,
        val status: Int,
        val updatedAt: Long,
        val userId: String
    ) {
        data class PackageId(
            val _id: String,
            val description: String,
            val durations: List<Duration>,
            val image: String,
            val name: String,
            val packageId: String,
            val termsAndCondition: String
        ) {
            data class Duration(
                val _id: String,
                val duration: Int,
                val packagePrice: Int
            )
        }

        data class RestId(
            val _id: String,
            val active: Boolean,
            val addressDetails: AddressDetails,
            val documents: Documents,
            val location: Location,
            val ownerName: String,
            val resName: String
        ) {
            data class AddressDetails(
                val address: String,
                val building: String,
                val postalCode: String,
                val resLogo: String,
                val street: String
            )

            data class Documents(
                val closingTime: String,
                val idProof: String,
                val license: String,
                val openingTime: String,
                val workingDays: List<String>?=null
            )

            data class Location(
                val coordinates: List<Double>,
                val type: String
            )
        }
    }
}