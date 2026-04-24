package com.fluper.curve_user_android.request

data class SocialSignUpRequest(
    val fullName: String,
    val socialType: Int,       // 1 → Google, 2 → Facebook, 3 → Apple
    val uniqueId: String,      // social login unique ID
    val profileImage: String,
    val deviceType: Int,       // 1 → Android, 2 → iOS, 3 → Web
    val deviceToken: String
)
