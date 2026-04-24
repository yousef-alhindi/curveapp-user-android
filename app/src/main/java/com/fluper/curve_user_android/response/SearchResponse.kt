package com.fluper.curve_user_android.response


data class SearchResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val count: Int,
        val list: List<AllRestaurantResponse.Data>
    )
    }