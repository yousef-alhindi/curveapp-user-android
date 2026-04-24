package com.fluper.curve_user_android.request

data class UpdateAddressRequest(
    val addressId: String?,
    val address: String?,
    val addressLabel: Int?,
    val buildingName: String?,
    val houseNo: String?,
    val landmarkName: String?,
    val lat: Double?,
    val long: Double?,
    val remark: String?
)