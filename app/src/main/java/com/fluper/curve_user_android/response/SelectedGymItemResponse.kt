package com.fluper.curve_user_android.response

data class SelectedGymItemResponse(
    val `data`: Data?=null,
    val message: String,
    var success: Boolean
) {
    data class Data(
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
            val createdAt: Long,
            val description: String,
            val durations: List<Duration>,
            val gender: String,
            val gymId: String,
            val image: String,
            val isBlocked: Boolean,
            val isDeleted: Boolean,
            val name: String,
            val termAndCond: String,
            val updatedAt: Long
        ) {
            data class Duration(
                val _id: String,
                val duration: Int,
                val price: Int
            )
        }
    }
}