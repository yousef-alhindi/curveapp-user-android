package com.fluper.curve_user_android.response

data class AdminPackageGetCartResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val createdAt: Long,
        val isDeleted: Boolean,
        val packageId: PackageId,
        val restaurants: List<Restaurant>,
        val status: Int,
        val totalAmount: Int?,
        val updatedAt: Long,
        val userId: String
    ) {
        data class PackageId(
            val _id: String,
            val description: String,
            val duration: Int,
            val goal: Int,
            val image: String,
            val name: String,
            val packageId: String,
            val price: Int,
            val termAndCondition: String,
            val upTo: Int
        )

        data class Restaurant(
            val _id: Id,
            val amount: Int,
            val startDate: Long
        ) {
            data class Id(
                val _id: String,
                val countryCode: String,
                val email: String,
                val mobileNumber: String,
                val ownerName: String,
                val profileImage: String,
                val profileType: Int,
                val resCategory: List<String>,
                val resName: String
            )
        }
    }
}