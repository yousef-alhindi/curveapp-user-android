package com.fluper.curve_user_android.ui.home.response.loginModel

data class UserRequest(
    val countryCode: String,
    val mobileNumber: String,
    val lat: Double,
    val long: Double,
    val deviceType: Int,
    val deviceToken: String
)




