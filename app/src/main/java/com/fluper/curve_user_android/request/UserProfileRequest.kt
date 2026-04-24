package com.fluper.curve_user_android.request

data class UserProfileRequest(
    val fullName: String,
    val height: String,
    val weight: String,
    val profileImage: String,
    val dob: String,
    val gender: Int,
    val mobileNumber: String? = null,
    val countryCode: String? = null,
)

data class UserProfileResponse(
    val success: Boolean,
    val message: String,
    val data: UserData?
)

data class UserData(
    val location: Location,
    val _id: String,
    val countryCode: String,
    val mobileNumber: Long,
    val fullName: String,
    val gender: Int,
    val height: String,
    val weight: String,
    val profileImage: String,
    val isMobileVerified: Boolean,
    val isProfileCompleted: Boolean,
    val otp: Int,
    val isBlocked: Boolean,
    val isDeleted: Boolean,
    val deviceType: Int,
    val deviceToken: String,
    val accessToken: String,
    val lastLogin: Long,
    val createdAt: Long,
    val updatedAt: Long,
    val dob: String
)

data class Location(
    val type: String,
    val coordinates: List<Double>
)
