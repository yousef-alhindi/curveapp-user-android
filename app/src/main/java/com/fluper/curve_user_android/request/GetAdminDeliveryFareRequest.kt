package com.fluper.curve_user_android.request

data class GetAdminDeliveryFareRequest(
    val addressCoordinates: List<Double>,
    val duration: Int,
    val restaurants: List<String>
)