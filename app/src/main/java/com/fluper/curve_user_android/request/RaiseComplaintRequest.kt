package com.fluper.curve_user_android.request
import com.google.gson.annotations.SerializedName
data class RaiseComplaintRequest(
    @SerializedName("query")
    val query: String? = null,
    @SerializedName("service")
    val service: String,
    val item: String
)


