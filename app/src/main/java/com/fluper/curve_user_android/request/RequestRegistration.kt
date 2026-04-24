package com.fluper.curve_user_android.request

data class RequestRegistration(
    var countryCode: String?,
    var mobileNumber: String?,
    var lat: Double?,
    var long: Double?,
    var deviceType: String?,
    var deviceToken: String?
)