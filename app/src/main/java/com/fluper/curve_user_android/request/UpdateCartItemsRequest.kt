package com.fluper.curve_user_android.request

data class UpdateCartItemsRequest(
    val cartId: String,
    val customizationId: String,
    val customize: List<String>,
    val instructions: String,
    val itemId: String
)