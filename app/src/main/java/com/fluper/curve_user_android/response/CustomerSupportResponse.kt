package com.fluper.curve_user_android.response
import com.google.gson.annotations.SerializedName
data class CustomerSupportResponse(
    @SerializedName("data")
    val `data`: Data? = null,
    @SerializedName("message")
    val message: String? = null,
    @SerializedName("success")
    val success: Boolean? = null
) {
    data class Data(
        @SerializedName("list")
        val list: List<Item0?>? = null,
        @SerializedName("total")
        val total: Int? = null
    ) {
        data class Item0(
            @SerializedName("createdAt")
            val createdAt: String,
            @SerializedName("_id")
            val id: String? = null,
            @SerializedName("image")
            val image: String? = null,
            @SerializedName("isDeleted")
            val isDeleted: Boolean? = null,
            @SerializedName("item")
            val item: Int? = null,
            @SerializedName("query")
            val query: String? = null,
            @SerializedName("service")
            val service: Int? = null,
            @SerializedName("status")
            val status: Boolean? = null,
            @SerializedName("supportStatus")
            val supportStatus: Int? = null,
            @SerializedName("ticketId")
            val ticketId: String? = null,
            @SerializedName("updatedAt")
            val updatedAt: Long? = null,
            @SerializedName("userId")
            val userId: String? = null
        )
    }
}


