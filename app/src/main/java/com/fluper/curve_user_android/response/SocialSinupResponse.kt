package com.fluper.curve_user_android.response
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class SocialSinupResponse(
    @SerialName("data")
    val `data`: Data?,
    @SerialName("message")
    val message: String?,
    @SerialName("success")
    val success: Boolean?
) {
    @Serializable
    data class Data(
        @SerialName("accessToken")
        val accessToken: String?,
        @SerialName("user")
        val user: User?
    ){
        @Serializable
        data class User(
            @SerialName("accessToken")
            val accessToken: Any?,
            @SerialName("countryCode")
            val countryCode: String?,
            @SerialName("createdAt")
            val createdAt: Long?,
            @SerialName("deviceToken")
            val deviceToken: String?,
            @SerialName("deviceType")
            val deviceType: Int?,
            @SerialName("dob")
            val dob: String?,
            @SerialName("fullName")
            val fullName: String?,
            @SerialName("gender")
            val gender: Int?,
            @SerialName("height")
            val height: Int?,
            @SerialName("_id")
            val id: String?,
            @SerialName("isBlocked")
            val isBlocked: Boolean?,
            @SerialName("isDeleted")
            val isDeleted: Boolean?,
            @SerialName("isMobileVerified")
            val isMobileVerified: Boolean?,
            @SerialName("isProfileCompleted")
            val isProfileCompleted: Boolean?,
            @SerialName("lastLogin")
            val lastLogin: Long?,
            @SerialName("location")
            val location: Location?,
            @SerialName("mobileNumber")
            val mobileNumber: String?,
            @SerialName("otp")
            val otp: Int?,
            @SerialName("profileImage")
            val profileImage: String?,
            @SerialName("socialType")
            val socialType: String?,
            @SerialName("uniqueId")
            val uniqueId: String?,
            @SerialName("updatedAt")
            val updatedAt: Long?,
            @SerialName("weight")
            val weight: Int?
        ) {
            @Serializable
            data class Location(
                @SerialName("coordinates")
                val coordinates: List<Any?>?,
                @SerialName("type")
                val type: String?
            )
        }

    }
}



