package com.fluper.curve_user_android.response

data class GetSupplementWishListResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val addressDetails: AddressDetails,
        val deliveryAmount: Int,
        val distanceInKm: Int,
        val isWishlist: Boolean,
        val location: Location,
        val name: String,
        val ownerName: String
    ) {
        data class AddressDetails(
            val address: String,
            val building: String,
            val postalCode: String,
            val street: String,
            val supLogo: String
        )

        data class Location(
            val coordinates: List<Double>,
            val type: String
        )
    }
}