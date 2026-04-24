package com.fluper.curve_user_android.response

data class NavigateResponse(
    val `data`: Data?=null,
    val message: String,
    val status: Boolean
) {
    data class Data(
        val _id: String,
        val deliveryBoyId: DeliveryBoyId
    ) {
        data class DeliveryBoyId(
            val _id: String,
            val countryCode: String,
            val location: Location,
            val mobileNumber: String,
            val name: String,
            val profileImage: String
        ) {
            data class Location(
                val coordinates: List<Double>,
                val type: String
            )
        }
    }
}