package com.fluper.curve_user_android.response

data class AdminAllRestaurantsResponse(
    val `data`: Data?=null,
    val message: String,
    val status: Boolean
) {
    data class Data(
        val _id: String,
        val restaurants: List<Restaurant>
    ) {
        data class Restaurant(
            val _id: String,
            val dates: List<Date>,
            val expired: Boolean,
            val packageDetails: PackageDetails,
            val restData: RestData,
            val startDate: Long,
            val time: Long,
            val daysLeft:Int?=null,
            val isMigrate:Boolean?=null,
            val suspended:Boolean?=false,
            val suspendReason:String?=""
        ) {
            data class Date(
                val date: Long,
                val status: Int
            )

            data class PackageDetails(
                val categories: List<Category>
            ) {
                data class Category(
                    val _id: String,
                    val category: String,
                    val substituteItems: List<Any>
                )
            }

            data class RestData(
                val ownerName: String,
                val resName: String
            )
        }
    }
}