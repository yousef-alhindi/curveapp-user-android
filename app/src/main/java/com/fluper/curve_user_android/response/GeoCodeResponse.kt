package com.fluper.curve_user_android.response

data class GeocodeResponse(
    val results: List<Result>?=null,
    val status: String?=null
)

data class Result(
    val place_id: String,
    // Other fields can be added as necessary
)