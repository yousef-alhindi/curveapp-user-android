package com.fluper.curve_user_android.response

data class GymPackagePlacedResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val active: Boolean,
        val amountPaid: Int,
        val createdAt: Long,
        val discount: Int,
        val endDate: Long,
        val gymCartId: GymCartId,
        val gymId: GymId,
        val paymentId: String,
        val paymentMethod: Int,
        val promoCodeId: String,
        val startDate: Long,
        val subscriptionId: String,
        val updatedAt: Long,
        val userId: String
    ) {
        data class GymCartId(
            val __v: Int,
            val _id: String,
            val amount: Int,
            val createdAt: Long,
            val duration: Int,
            val gymId: String,
            val isDeleted: Boolean,
            val packageId: PackageId,
            val status: Int,
            val updatedAt: Long,
            val userId: String
        ) {
            data class PackageId(
                val _id: String,
                val description: String,
                val gender: String,
                val name: String,
                val termAndCond: String
            )
        }

        data class GymId(
            val _id: String,
//            val averageRating: Int,
            val location: Location,
            val name: String,
            val reviews: List<Review>?=null
        ) {
            data class Location(
                val coordinates: List<Double>,
                val type: String
            )

            data class Review(
                val _id: String,
                val createdAt: Long,
                val gymId: String,
                val isDeleted: Boolean,
                val items: List<Any>,
                val review: String,
                val star: Int,
                val status: Boolean,
                val subscriptionId: String,
                val updatedAt: Long,
                val userId: String
            )
        }
    }
}