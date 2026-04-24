package com.fluper.curve_user_android.response

data class AppliedPromocodeAppliedResponse(
    val `data`: Data?=null,
    val message:String?=null,
    var status:Boolean
    ) {
    data class Data(
        val discount: Int
    )
}