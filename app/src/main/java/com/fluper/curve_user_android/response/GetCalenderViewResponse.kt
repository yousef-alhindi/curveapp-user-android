package com.fluper.curve_user_android.response

data class GetCalenderViewResponse(
    val `data`: Data?=null,
    val message: String,
    val status: Boolean
) {
    data class Data(
        val _id: String,
        val dates: List<Date>,
        val endDate: Long,
        val startDate: Long,
        val time: Long,
        val daysLeft:Int?=null
    ) {

    }
}
data class Date(
    val date: Long,
    var status: Int
)