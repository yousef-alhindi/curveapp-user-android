package com.fluper.curve_user_android.request

data class GetDeliveryDarePackageRequest(
    val addressCoordinates: List<Double>,
    val duration: Int,
    val restaurantCoordinates: List<Double>
)