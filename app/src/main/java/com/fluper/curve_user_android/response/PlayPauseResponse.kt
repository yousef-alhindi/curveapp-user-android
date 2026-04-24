package com.fluper.curve_user_android.response

data class PlayPauseResponse(
    val `data`: Data?=null,
    val message: String,
    var status: Boolean
) {
    data class Data(
        val dates: List<Date>?=null,
        val packageOrderId: String,
        val restId: String
    ) {
        data class Date(
            val date: Long,
            val status: Int
        )
    }
}