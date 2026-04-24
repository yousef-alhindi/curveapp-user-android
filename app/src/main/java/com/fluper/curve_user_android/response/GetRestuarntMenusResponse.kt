package com.fluper.curve_user_android.response

data class GetRestuarntMenusResponse(
    val message: String?,
    val success: Boolean?,
    var `data`: List<Data>?=null,

    ) {
    data class Data(
        val _id: String?,
        val menuCount: Int?,
        val resCategory: String?
    )
}