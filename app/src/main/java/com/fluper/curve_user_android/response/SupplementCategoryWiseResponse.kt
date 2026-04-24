package com.fluper.curve_user_android.response

data class SupplementCategoryWiseResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val categoryName: String,
        val description: String,
        val position: Int,
        val status: Int,
        val supplementSellers: List<SupplementSeller>?=null
    ) {
        data class SupplementSeller(
            val _id: String,
            val active: Boolean,
            val addressDetails: AddressDetails,
            val colorCode: String,
            val deliveryAmount: Int,
            val deliveryEstimatedTime: String,
            val distance: Double,
            val distanceInKm: Double,
            val documents: Documents,
            val email: String,
            val freeDeliveryAmount: Int,
            val isDelivery: Boolean,
            val isPickUp: Boolean,
            val location: Location,
            val name: String,
            val ownerName: String,
            val supplementStatus: Int
        ) {
            data class AddressDetails(
                val address: String,
                val building: String,
                val postalCode: String,
                val street: String,
                val supLogo: String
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
        }
    }
}