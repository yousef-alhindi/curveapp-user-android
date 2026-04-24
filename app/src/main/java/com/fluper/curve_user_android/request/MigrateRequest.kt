package com.fluper.curve_user_android.request

data class MigrateRequest(
    val address: String,
    val addressLabel: String,
    val buildingName: String,
    val countryCode: String,
    val firstName: String,
    val houseNo: String,
    val landmarkName: String,
    val lastName: String,
    val lat: String,
    val long: String,
    val mobileNumber: String,
    val remark: String,
    val restId: String,
    val orderId:String
)