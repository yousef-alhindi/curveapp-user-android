package com.fluper.curve_user_android.request

import com.fluper.curve_user_android.response.Date

data class PlayPauseRequest(
    val dates: List<Date>,
    val packageOrderId: String,
    val restId: String
) {

}