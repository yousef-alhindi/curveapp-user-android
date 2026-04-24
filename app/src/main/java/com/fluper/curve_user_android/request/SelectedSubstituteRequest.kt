package com.fluper.curve_user_android.request

data class SelectedSubstituteRequest(
    val categoryId: String,
    val mainItemId: String,
    val packageOrderId: String,
    val restId: String,
    val substituteItemId: String
)