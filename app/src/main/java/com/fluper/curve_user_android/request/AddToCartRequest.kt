package com.fluper.curve_user_android.request

data class AddToCartRequest(
    val itemId: String,
    val quantity: Int,
    val customize: List<String>?=null,
    val instructions:String?=null,
    val type:String?=null,
    val deliveryOption:Int?=null)