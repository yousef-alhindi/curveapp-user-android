package com.fluper.curve_user_android.response

data class GetAllCuisineResponse(
    val message: String?,
    val success: Boolean?,
    val `data`: List<Data>?=null,
    ) {
    data class Data(
        val _id: String?,
        val createdAt: Long?,
        val isDeleted: Boolean?,
        val resCategory: String?,
        val cuisineName: String?,
        val status: Boolean?,
        val updatedAt: Long?
    )
}