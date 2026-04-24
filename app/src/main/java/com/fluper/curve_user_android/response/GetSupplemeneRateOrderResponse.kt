package com.fluper.curve_user_android.response

data class GetSupplemeneRateOrderResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val name: String,
        val rating:Int?=null,
        val review:String?=null
    )
}