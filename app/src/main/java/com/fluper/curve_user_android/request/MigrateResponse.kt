package com.fluper.curve_user_android.request

data class MigrateResponse(
    val message: String,
    var status: Boolean,
    val `data`: Data?=null,

    ) {
    class Data
}