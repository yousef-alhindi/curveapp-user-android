package com.fluper.curve_user_android.response

data class GetAdminPackageCartResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val createdAt: Long,
        val isDeleted: Boolean,
        val packageId: PackageId,
        val restaurants: List<Restaurant>,
        val status: Int,
        val totalAmount: Int,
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
            val packageId: String?,
            val price: Int,
            val termAndCondition: String,
            val upTo: Int
        )

        data class Restaurant(
            val _id: Id,
            val amount: Int
        ) {
            data class Id(
                val _id: String,
                val active: Boolean,
                val addressDetails: AddressDetails,
                val countryCode: String,
                val documents: Documents,
                val email: String,
                val mobileNumber: String,
                val ownerName: String,
                val profileImage: String,
                val profileType: Int,
                val resCategory: List<String>,
                val resName: String,
                var selectedDate:String? = "DD/MM/YYYY",
                var selectedTimeStr:String?="HH:MM:SS",
                var selectedTime:Long? =0L,
                var anySuggestion:String?=""
            ) {
                data class AddressDetails(
                    val address: String,
                    val building: String,
                    val postalCode: String,
                    val resLogo: String,
                    val street: String
                )

                data class Documents(
                    val closingTime: String,
                    val idProof: String,
                    val license: String,
                    val openingTime: String,
                    val workingDays: List<String>?=null
                )
            }
        }
    }
}