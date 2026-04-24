package com.fluper.curve_user_android.response

data class OtpResponse(
    val data: OtpData?,
    val message: String,
    val success: Boolean
)

data class OtpData(
    val _id: String,
    val accessToken: String,
    val address: String,
    val countryCode: String,
    val createdAt: Long,
    val deviceToken: String,
    val deviceType: Int,
    val email: String,
    val firstName: String,
    val isBlocked: Boolean,
    val isDeleted: Boolean,
    val isMobileVerified: Boolean,
    val isProfileCompleted: Boolean,
    val lastLogin: Long,
    val lastName: String,
    val location: Location,
    val mobileNumber: Long,
    val otp: Int,
    val profileImage: String,
    val updatedAt: Long,
    val fullName:String,
    val gender:Int,
    val height: String,
    val weight: String,
    val dob:String
) {

    data class Location(val coordinates: List<Double>, val type: String
    )
}