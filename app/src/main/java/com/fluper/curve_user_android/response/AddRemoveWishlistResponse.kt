package com.fluper.curve_user_android.response

data class AddRemoveWishlistResponse(
    val message: String,
    var success: Boolean,
    val `data`: Data?=null,
    ) {
    class Data
}