package com.fluper.curve_user_android.response
import com.google.gson.annotations.SerializedName
data class RaiseCompalaintResponse(
    @SerializedName("data")
    val `data`: Data? = null,
    @SerializedName("message")
    val message: String? = null,
    @SerializedName("success")
    val success: Boolean? = null
) {
    class Data
}