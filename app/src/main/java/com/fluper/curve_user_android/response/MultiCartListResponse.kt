package com.fluper.curve_user_android.response

data class MultiCartListResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val amount: Int,
        val bundles: List<Bundle>?=null,
        val items: List<Item>,
        val supplementSeller: SupplementSeller?=null,
        val quantity: Int?
    ) {
        data class Bundle(
            val _id: String,
            val amount: Int,
            val bundleId: String,
            val quantity: Int
        )

        data class Item(
            val _id: String,
            val amount: Int,
            val itemId: String,
            val quantity: Int,
            val stockId: String
        )

        data class SupplementSeller(
            val _id: String,
            val addressDetails: AddressDetails,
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
}