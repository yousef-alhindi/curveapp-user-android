package com.fluper.curve_user_android.response

data class UpdateAddressResponse(
    val address: Address?=null,
    val message: String,
    var success: Boolean
) {
    data class Address(
        val __v: Int,
        val _id: String,
        val address: String,
        val addressLabel: Int,
        val buildingName: String,
        val createdAt: Long,
        val houseNo: String,
        val isDeleted: Boolean,
        val landmarkName: String,
        val location: Location,
        val remark: String,
        val updatedAt: Long,
        val userId: String
    ) {
        data class Location(
            val coordinates: List<Double>,
            val type: String
        )
    }
}