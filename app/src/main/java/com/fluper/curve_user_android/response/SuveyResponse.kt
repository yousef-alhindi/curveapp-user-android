package com.fluper.curve_user_android.response

data class SuveyResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val caloricIntake: Double,
        val goal: String,
        val totalPackages:String
    )
}