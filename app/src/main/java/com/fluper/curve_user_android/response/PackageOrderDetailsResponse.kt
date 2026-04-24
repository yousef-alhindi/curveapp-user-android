package com.fluper.curve_user_android.response

data class PackageOrderDetailsResponse(
    val `data`: Data?=null,
    val message: String,
    val status: Boolean
) {
    data class Data(
        val carbsPercentage: String,
        val fatPercentage: String,
        val orderId: String,
        val packageDates: List<PackageDate>,
        val proteinPercentage: String,
        val ratingByUsers: Int,
        val ratingStar: Int,
        val restAddress: RestAddress,
        val restImage: String,
        val restName: String,
        val totalCalories: Int,
        val totalKm: Int,
        val totalProtein: Int,
        val totalcarbs: Int,
        val totalfat: Int,
        var suspended:Boolean?=false,
        var suspendReason:String?=""
    ) {
        data class PackageDate(
            val date: Long,
            val status: Int
        )

        data class RestAddress(
            val address: String,
            val building: String,
            val postalCode: String,
            val resLogo: String,
            val street: String
        )
    }
}