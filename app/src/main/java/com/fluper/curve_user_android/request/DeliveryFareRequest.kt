package com.fluper.curve_user_android.request

data class DeliveryFareRequest(
    val addressCoordinates: List<Double>?,
    val restaurantCoordinates: List<Double?>?
)

data class DeliveryFareSupplementsRequest(
    val addressCoordinates:List<Double>?,
    val supCoordinates:List<Double?>?
)