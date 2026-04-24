package com.fluper.curve_user_android.response


import com.google.gson.annotations.SerializedName

data class DashboardBannerResp1(
    @SerializedName("data")
    var `data`: List<Data>?,
    @SerializedName("message")
    var message: String,
    @SerializedName("success")
    var success: Boolean
) {
    data class Data(
        @SerializedName("createdAt")
        var createdAt: Long,
        @SerializedName("_id")
        var id: String,
        @SerializedName("image")
        var image: String,
        @SerializedName("name")
        var name: String,
        @SerializedName("percentage")
        var percentage: String,
        @SerializedName("service")
        var service: String,
        @SerializedName("updatedAt")
        var updatedAt: Long
    )
}